package com.hjay.mydemo.rabbitmq.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DirectConfiguration {

    @Bean
    public DirectExchange directExchange() {
//        使用构造器
//        ExchangeBuilder exchangeBuilder = ExchangeBuilder.fanoutExchange(FanoutExchange.class.getName());
        return new DirectExchange("hello.direct2");
    }

    @Bean
    public Queue directQueue3() {
//        使用构造器
//        QueueBuilder.durable().build();
        return new Queue("direct.queue3");
    }

    /**
     * 绑定交换机和队列,但是每次只能绑定一个
     * @param directQueue3
     * @param directExchange
     * @return
     */
    @Bean
    public Binding directBinding3(Queue directQueue3, DirectExchange directExchange) {
        return BindingBuilder.bind(directQueue3).to(directExchange).with("black");
    }

    @Bean
    public Queue directQueue4() {
        return new Queue("direct.queue4");
    }

    @Bean
    public Binding directBinding4(Queue directQueue4, DirectExchange directExchange) {
        return BindingBuilder.bind(directQueue4).to(directExchange).with("pink");
    }
}
