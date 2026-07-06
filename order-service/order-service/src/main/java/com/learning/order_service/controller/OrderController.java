package com.learning.order_service.controller;

import com.learning.order_service.dto.OrderRequest;
import com.learning.order_service.dto.OrderResponse;
import com.learning.order_service.entity.Order;
import com.learning.order_service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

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
    public OrderResponse createOrder(@Valid @RequestBody OrderRequest order){

        return service.placeOrder(order);
    }

    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable Long id){
        return  service.getOrder(id);
    }
}
