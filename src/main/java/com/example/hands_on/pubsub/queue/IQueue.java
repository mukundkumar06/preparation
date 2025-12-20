package com.example.hands_on.pubsub.queue;

import com.example.hands_on.pubsub.common.Message;

public interface IQueue {
    void publish(Message message);
    Message poll();
}
