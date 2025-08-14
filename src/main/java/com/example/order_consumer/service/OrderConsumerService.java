package com.example.order_consumer.service;

import com.example.order_consumer.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumerService {

   /* @KafkaListener(topics = "orders-topic", groupId = "order-consumer-group")
    public void consumeOrder(String message) {
        System.out.println("Received Order: " + message);
    }*/

   /* @KafkaListener(topics = "order-topic1",groupId = "order-group")
    public void consumeEvents(Order order) {
        System.out.println("consumer consume the events {} "+ order.toString());
    }*/
}

