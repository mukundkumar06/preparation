package com.example.hands_on.pubsub.producer.controller;

import com.example.hands_on.pubsub.common.Message;
import com.example.hands_on.pubsub.producer.service.IProducer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/producer")
public class MessageProducerController {
    private final IProducer producer;

    public MessageProducerController(IProducer producer) {
        this.producer = producer;
    }

    @PostMapping("messages")
    public ResponseEntity<String> publishMessage(@RequestBody Message message) {
        producer.publishMessage(message);
        return new ResponseEntity<>(message.content(), HttpStatus.OK);
    }
}
