package com.example.order_consumer.service;

import com.example.order_consumer.model.Order;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.retrytopic.DltStrategy;
import org.springframework.kafka.retrytopic.TopicSuffixingStrategy;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumerListener {

    @RetryableTopic(
            attempts = "3", // total tries: 1 main + 2 retries
            backoff = @Backoff(delay = 2000, multiplier = 2.0),
            dltStrategy = DltStrategy.FAIL_ON_ERROR
    )
    @KafkaListener(topics = "orders-topic", groupId = "order-group", containerFactory = "orderKafkaListenerContainerFactory")
    public void consumeOrder(Order order, Acknowledgment ack) {
        System.out.println("📥 Received order: " + order);
        if ("FAIL".equalsIgnoreCase(order.getName())) {
            throw new RuntimeException("❌ Simulated failure for order: " + order.getId());
        }
        ack.acknowledge();
    }

    @KafkaListener(topics = "orders-topic.DLT", groupId = "order-dlt-group", containerFactory = "orderKafkaListenerContainerFactory")
    public void consumeDLT(Order order) {
        System.err.println("💀 DLT received order: " + order);
    }
    @DltHandler
    public void processDeadLetter(Order order) {
        System.err.println("🚨 Sent to DLT: " + order);
        // Save to DB, send alert, etc.
    }
}
