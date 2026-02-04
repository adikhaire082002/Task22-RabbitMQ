package com.example.procedure.controller;

import com.example.procedure.service.MessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.procedure.dto.Order;

@RestController
@RequestMapping("/api")
public class MessageController {

    @Autowired
    private MessageProducer producer;

    @PostMapping("/sendmsg")
    public String sendMessage(@RequestParam String message) {
        producer.sendMessage(message);
        return "Message sent to RabbitMQ";
    }



    @PostMapping("/sendOrder")
    public String sendOrder(@RequestBody Order order) {
        producer.sendOrder(order);
        return "Order sent to RabbitMQ";
    }
}