package com.example.hands_on.pubsub.producer.service;

import com.example.hands_on.pubsub.common.Message;
import com.example.hands_on.pubsub.queue.IQueue;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer implements IProducer {
    private final IQueue queue;

    public MessageProducer(IQueue queue) {
        this.queue = queue;
    }

    @Override
    public void publishMessage(Message message) {
        queue.publish(message);
    }
}
