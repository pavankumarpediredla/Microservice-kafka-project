package com.learning.notification_service.consumer;

import com.learning.notification_service.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    @KafkaListener(
            topics = "order-topic",
            groupId = "notificication-group"
    )
    public void consume(Order order){
        System.out.println("===============================");
        System.out.println("Notification Service");
        System.out.println("Customer : " + order.getCustomer());
        System.out.println("Product  : " + order.getProduct());
        System.out.println("Sending Email...");
        System.out.println("Sending SMS...");
        System.out.println("Notification Sent");
        System.out.println("===============================");
    }
}
