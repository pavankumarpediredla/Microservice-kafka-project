package com.learning.order_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

    public NewTopic orderTopic(){
        return new NewTopic("order-topic",1,(short)1);
    }
}
