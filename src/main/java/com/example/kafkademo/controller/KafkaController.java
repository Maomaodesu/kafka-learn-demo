package com.example.kafkademo.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.kafkademo.entity.Message;
import com.example.kafkademo.mapper.MessageMapper;
import com.example.kafkademo.service.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {

    @Autowired
    private KafkaProducerService kafkaProducerService;
    
    @Autowired
    private MessageMapper messageMapper;

    @PostMapping("/send")
    public String sendMessage(@RequestParam("topic") String topic, @RequestParam("message") String message) {
        kafkaProducerService.sendMessage(topic, message);
        return "Message sent to topic: " + topic;
    }
    
    /**
     * 获取所有消息
     */
    @GetMapping("/messages")
    public List<Message> getAllMessages() {
        return messageMapper.selectList(null);
    }
    
    /**
     * 根据主题获取消息
     */
    @GetMapping("/messages/topic/{topic}")
    public List<Message> getMessagesByTopic(@PathVariable String topic) {
        QueryWrapper<Message> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("topic", topic);
        return messageMapper.selectList(queryWrapper);
    }
    
    /**
     * 分页获取消息
     */
    @GetMapping("/messages/page")
    public Page<Message> getMessagesByPage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        Page<Message> pageObj = new Page<>(page, size);
        return messageMapper.selectPage(pageObj, null);
    }
    
    /**
     * 根据时间范围获取消息
     */
    @GetMapping("/messages/time-range")
    public List<Message> getMessagesByTimeRange(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime) {
        QueryWrapper<Message> queryWrapper = new QueryWrapper<>();
        queryWrapper.between("created_at", startTime, endTime);
        return messageMapper.selectList(queryWrapper);
    }
    
    /**
     * 获取消息统计信息
     */
    @GetMapping("/messages/stats")
    public Map<String, Object> getMessageStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // 总消息数
        long totalMessages = messageMapper.selectCount(null);
        stats.put("totalMessages", totalMessages);
        
        // 按主题分组统计
        List<Map<String, Object>> topicStats = messageMapper.selectMaps(
            new QueryWrapper<Message>()
                .select("topic", "COUNT(*) as count")
                .groupBy("topic")
        );
        stats.put("topicStats", topicStats);
        
        return stats;
    }
}