package com.learning.order_service.service;

import com.learning.order_service.dto.OrderRequest;
import com.learning.order_service.dto.OrderResponse;
import com.learning.order_service.entity.Order;
import com.learning.order_service.event.OrderCreatedEvent;
import com.learning.order_service.exception.OrderNotFoundException;
import com.learning.order_service.mapper.OrderMapper;
import com.learning.order_service.producer.OrderProducer;
import com.learning.order_service.reposiory.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderProducer producer;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderService(OrderProducer producer, OrderRepository orderRepository, OrderMapper orderMapper){
        this.producer = producer;
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
    }

    public OrderResponse placeOrder(OrderRequest orderRequest){

        System.out.println("Saving Order to Database...");

//        Order order = new Order();
//        order.setCustomer(orderRequest.getCustomer());
//        order.setProduct(orderRequest.getProduct())
//        reduce the boiler plate code. using the MapStruct mapper
        Order order = orderMapper.toEntity(orderRequest);

        Order savedOrder = orderRepository.save(order);

        System.out.println("Publishing Order to Kafka...");

        OrderCreatedEvent orderEvent = new OrderCreatedEvent();
        orderEvent.setCustomer(savedOrder.getCustomer());
        orderEvent.setProduct(savedOrder.getProduct());
        //

        producer.sendOrder(orderEvent);

        System.out.println("Order Completed.");
        return orderMapper.toResponse(savedOrder);
    }

    public OrderResponse getOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with id " + id));

        return orderMapper.toResponse(order);
    }
}
