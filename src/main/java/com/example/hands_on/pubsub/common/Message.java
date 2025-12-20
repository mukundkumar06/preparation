package com.example.hands_on.pubsub.common;

import lombok.NonNull;

public record Message(@NonNull String content, @NonNull String topic) {
}
