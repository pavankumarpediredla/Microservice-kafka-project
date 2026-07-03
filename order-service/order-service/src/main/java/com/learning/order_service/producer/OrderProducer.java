package com.learning.order_service.producer;

import com.learning.order_service.model.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderProducer {

    private final KafkaTemplate<String,Order> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(Order order){
        kafkaTemplate.send("order-topic",order);

        System.out.println("Order sent to Kafka : " + order);
    }
}
