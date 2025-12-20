package com.example.hands_on.pubsub.consumer.controller;

import com.example.hands_on.pubsub.common.Message;
import com.example.hands_on.pubsub.consumer.service.IConsumer;
import com.example.hands_on.pubsub.producer.service.IProducer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consumer")
public class MessageConsumerController {
    private final IConsumer consumer;

    public MessageConsumerController(IConsumer consumer) {
        this.consumer = consumer;
    }

    @GetMapping("messages")
    public ResponseEntity<Message> consumeMessage() {
        final Message message = consumer.consumeMessage();
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}
