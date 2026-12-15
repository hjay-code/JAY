package com.hjay.mydemo.rabbitmq.config;

import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataConvertConfig {

    @Bean
    public MessageConverter messageConverter(){
        Jackson2JsonMessageConverter messageConverter = new Jackson2JsonMessageConverter();
        // 设置自动生成唯一消息id
        messageConverter.setCreateMessageIds(true);
        return messageConverter;
    }
}
