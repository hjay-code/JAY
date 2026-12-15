package com.hjay.mydemo.rabbitmq.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
public class HelloMqListener {


    @RabbitListener(queues = "simple.queue")
    public void listenSimpleQueue(String msg) {
        log.info("监听到{}的消息:{}", "simple.queue", msg);
    }

    @RabbitListener(queues = "work.queue")
    public void listenWorkQueue1(String msg) {
        log.info("work 1 监听到{}的消息:{}", "work.queue", msg);
        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            log.error(e.getMessage());
        }
    }

    @RabbitListener(queues = "work.queue")
    public void listenWorkQueu2(String msg) {
        log.info("work 2 监听到{}的消息:{}", "work.queue", msg);
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            log.error(e.getMessage());
        }
    }

    @RabbitListener(queues = "fanout.queue1")
    public void listenFanoutQueu1(String msg) {
        log.info("监听到{}的消息:{}", "fanout.queue1", msg);
    }

    @RabbitListener(queues = "fanout.queue2")
    public void listenFanoutQueu2(String msg) {
        log.info("监听到{}的消息:{}", "fanout.queue2", msg);
    }

    @RabbitListener(queues = "direct.queue1")
    public void listenDirectQueu1(String msg) {
        log.info("监听到{}的消息:{}", "direct.queue1", msg);
    }

    @RabbitListener(queues = "direct.queue2")
    public void listenDirectQueu2(String msg) {
        log.info("监听到{}的消息:{}", "direct.queue2", msg);
    }


    @RabbitListener(queues = "topic.queue1")
    public void listenTopicQueu1(String msg) {
        log.info("监听到{}的消息:{}", "topic.queue1", msg);
    }

    @RabbitListener(queues = "topic.queue2")
    public void listenTopicQueu2(String msg) {
        log.info("监听到{}的消息:{}", "topic.queue2", msg);
    }



    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "direct.queue5", durable = "true"),
            exchange = @Exchange(name = "hello.direct3", type = ExchangeTypes.DIRECT),
            key = {"green", "white"}
    ))
    public void listenDirectQueu5(String msg) {
        log.info("监听到{}的消息:{}", "direct.queue5", msg);
    }


    @RabbitListener(queues = "object.queue")
    public void listenObjectQueue(Map<String, String> msg) {
        log.info("监听到{}的消息:{}", "object.queue", msg);
    }

    @RabbitListener(queues = "consumer.ack.queue")
    public void listenConsumerACK(String msg) throws Exception {
        log.info("监听到{}的消息:{}", "consumer.ack.queue", msg);
        throw new Exception("异常");
    }


    @RabbitListener(queues = "dlx.queue")
    public void listenDlxQueue(String msg) throws Exception {
        log.info("监听到{}的消息:{}", "dlx.queue", msg);
    }



}
