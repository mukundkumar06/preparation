package com.example.hands_on.pubsub.consumer.service;

import com.example.hands_on.pubsub.common.Message;
import com.example.hands_on.pubsub.queue.IQueue;
import org.springframework.stereotype.Component;

@Component
public class MessageConsumer implements IConsumer {
    private final IQueue queue;

    MessageConsumer(IQueue queue) {
        this.queue = queue;
    }

    @Override
    public Message consumeMessage() {
        return queue.poll();
    }
}
