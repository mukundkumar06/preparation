package com.example.hands_on.pubsub.queue;

import com.example.hands_on.pubsub.common.Message;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.Queue;

@Component
public class FIFOQueue implements IQueue {
    private final Queue<Message> queue;
    private final int maxSize;

    public FIFOQueue() {
        this.queue = new LinkedList<>();
        this.maxSize = 100;
    }

    @Override
    public void publish(Message message) {
        if (this.queue.size() < this.maxSize) {
            queue.add(message);
        } else {
            throw  new RuntimeException("Queue is full");
        }
    }

    @Override
    public Message poll() {
        if (!queue.isEmpty()) {
            return queue.poll();
        }
        throw new RuntimeException("Queue is empty");
    }
}
