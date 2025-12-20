package com.example.hands_on.pubsub.consumer.service;

import com.example.hands_on.pubsub.common.Message;

public interface IConsumer {
    Message consumeMessage();
}
