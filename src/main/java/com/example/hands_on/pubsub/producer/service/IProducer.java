package com.example.hands_on.pubsub.producer.service;

import com.example.hands_on.pubsub.common.Message;

public interface IProducer {
    void publishMessage(Message message);
}
