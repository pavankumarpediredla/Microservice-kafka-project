package com.learning.order_service.controller;

import com.learning.order_service.dto.OrderRequest;
import com.learning.order_service.dto.OrderResponse;
import com.learning.order_service.entity.Order;
import com.learning.order_service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service){
        this.service = service;
    }

///    1.Producer:
///     orderService is a Producer.
///    It doesn't know who will consume the message

///    2. Topic
///    Think of order-topic as a WhatsApp group.
///    Any consumer subscribed to this topic receives the messages.

///    3.Kafka Broker:
///    Kafka stores the messages until consumers read them.

///   A Kafka topic is a distributed log.

///    Think of it as a huge append-only file.

//    order-topic
//
//-----------------------------------------
//    Offset 0 -> Order1
//    Offset 1 -> Order2
//    Offset 2 -> Order3
//    Offset 3 -> Order4
//    Offset 4 -> Order5
//-----------------------------------------
//
///    Kafka never inserts in the middle.

///    Kafka never updates a message.

///    Kafka never deletes a single message.

///    It always appends to the end.

///    Kafka stores them like this:

///    Offset 0
///    {
///        Pizza
///    }
////
///    Offset 1
///    {
///        Burger
///    }

///    Offset 2
///    {
///       Coffee
///    }

////   Notice every message has an Offset.

////    We'll study offsets in detail later.
///Kafka simply moves the consumer's offset.
//
///    That's one of the reasons Kafka achieves such high throughput.
/// Why Kafka Is Fast

/// Traditional Queue:

/// Read

/// ↓

/// Delete

/// Kafka:

/// Read

/// ↓

/// Don't Delete

/// Kafka simply moves the consumer's offset.

/// That's one of the reasons Kafka achieves such high throughput.
/// Topic Retention

/// Suppose your topic contains:

/// Offset 0

/// Offset 1

/// Offset 2

/// Offset 3

/// Offset 4

/// A consumer reads all messages.

/// Does Kafka delete them?

/// ❌ No.

/// Kafka retains them based on its retention policy (for example, 7 days by default in many setups, unless configured differently).

/// So even after consuming:

/// Offset 0
/// Offset 1
/// Offset 2
/// Offset 3
/// Offset 4

/// The messages still exist in the topic until the retention policy removes them.

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest order){

        OrderResponse orderResponse = service.placeOrder(order);
        return ResponseEntity.ok(orderResponse);
    }

    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable Long id){
        return  service.getOrder(id);
    }
}
