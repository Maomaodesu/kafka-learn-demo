package com.example.kafkademo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.kafkademo.entity.Message;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MessageMapper extends BaseMapper<Message> {
}