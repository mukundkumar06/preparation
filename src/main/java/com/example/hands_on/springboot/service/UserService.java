package com.example.hands_on.springboot.service;

import com.example.hands_on.springboot.beans.User;
import com.example.hands_on.springboot.repository.IRepository;
import lombok.NonNull;
import org.springframework.stereotype.Service;

@Service
public class UserService implements IUserService {
    private final IRepository  repository;

    UserService(IRepository  repository) {
        this.repository = repository;
    }

    @Override
    public String createUser(@NonNull String userId) {
        final User user = new User(userId, userId);
        repository.addUser(user);
        return "welcome " + userId + "!";
    }
}
