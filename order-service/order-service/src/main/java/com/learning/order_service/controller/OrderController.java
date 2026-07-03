package com.learning.order_service.controller;

import com.learning.order_service.model.Order;
import com.learning.order_service.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service){
        this.service = service;
    }
    //1.Producer:
    // orderService is a Producer.
    //It doesn't know who will consume the message

//    2. Topic
//    Think of order-topic as a WhatsApp group.
//    Any consumer subscribed to this topic receives the messages.

//    3.Kafka Broker:
//    Kafka stores the messages until consumers read them.
    @PostMapping
    public String createOrder(@RequestBody Order order){
        service.placeOrder(order);
        return "Order sent Successfully";
    }
}
