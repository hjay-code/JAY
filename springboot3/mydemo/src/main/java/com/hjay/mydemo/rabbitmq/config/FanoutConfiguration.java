package com.hjay.mydemo.rabbitmq.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FanoutConfiguration {

    @Bean
    public FanoutExchange fanoutExchange() {
//        使用构造器
//        ExchangeBuilder exchangeBuilder = ExchangeBuilder.fanoutExchange(FanoutExchange.class.getName());
        return new FanoutExchange("hello.fanout2");
    }

    @Bean
    public Queue fanoutQueue3() {
//        使用构造器
//        QueueBuilder.durable().build();
        return new Queue("fanout.queue3");
    }

    /**
     * 绑定交换机和队列
     * @param fanoutQueue3
     * @param fanoutExchange
     * @return
     */
    @Bean
    public Binding fanoutBinding3(Queue fanoutQueue3, FanoutExchange fanoutExchange) {
//        使用方法来获取bean，根据spring 的规则，当容器刷新时，会根据方法判断是否有bean，直接获取容器中的bean
//        return BindingBuilder.bind(fanoutQueue3()).to(fanoutExchange());
        return BindingBuilder.bind(fanoutQueue3).to(fanoutExchange);
    }
}
