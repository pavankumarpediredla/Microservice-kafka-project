package com.learning.inventory_service.consumer;

import com.learning.inventory_service.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    @KafkaListener(
            topics = "order-topic",
            groupId = "inventory-group"
    )
    public void consume(Order order){
        System.out.println("================================");
        System.out.println("Inventory Service");
        System.out.println("Customer : " + order.getCustomer());
        System.out.println("Product  : " + order.getProduct());
        System.out.println("Updating Inventory...");
        System.out.println("================================");
    }

}
