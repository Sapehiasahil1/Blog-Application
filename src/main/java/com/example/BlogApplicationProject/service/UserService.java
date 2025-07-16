package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.User;

import java.util.List;

public interface UserService {

    User addUser(User user, int roleId);

    List<User> getAllUsers();
}
