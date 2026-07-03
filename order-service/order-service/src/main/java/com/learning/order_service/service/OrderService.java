package com.learning.order_service.service;

import com.learning.order_service.OrderServiceApplication;
import com.learning.order_service.model.Order;
import com.learning.order_service.producer.OrderProducer;
import com.learning.order_service.reposiory.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderProducer producer;
    private final OrderRepository orderRepository;

    public OrderService(OrderProducer producer, OrderRepository orderRepository){
        this.producer = producer;
        this.orderRepository = orderRepository;
    }

    public void placeOrder(Order order){

        System.out.println("Saving Order to Database...");

        orderRepository.save(order);

        System.out.println("Publishing Order to Kafka...");

        producer.sendOrder(order);

        System.out.println("Order Completed.");

    }
}
