package com.example.hands_on.springboot.repository;

import com.example.hands_on.springboot.beans.User;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class InMemoryRepository implements IRepository {
    private final Map<String, User> users;

    public InMemoryRepository() {
        users = new HashMap<>();
    }

    @Override
    public void addUser(User user) {
        if (!users.containsKey(user.getUserId())) {
            users.put(user.getUserId(), user);
        } else {
            throw new RuntimeException("User " + user.getUserId() + " already exists");
        }
    }
}
