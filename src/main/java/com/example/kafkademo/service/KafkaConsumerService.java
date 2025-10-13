package com.example.kafkademo.service;

import com.example.kafkademo.entity.Message;
import com.example.kafkademo.mapper.MessageMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @Autowired
    private MessageMapper messageMapper;

    @KafkaListener(topics = "test-topic", groupId = "kafka-demo-group")
    public void listenTestTopic(String message) {
        System.out.println("Received Message: " + message);
        
        // Save message to database
        Message msg = new Message(message, "test-topic");
        messageMapper.insert(msg);
    }
    
    @KafkaListener(topics = "another-topic", groupId = "kafka-demo-group")
    public void listenAnotherTopic(String message) {
        System.out.println("Received Message from another-topic: " + message);
        
        // Save message to database
        Message msg = new Message(message, "another-topic");
        messageMapper.insert(msg);
    }
}