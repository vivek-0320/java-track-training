package com.example.spring_rest.service;

import com.example.spring_rest.entity.User;
import com.example.spring_rest.exception.UserNotFoundException;

import java.util.List;

public interface UserService {
    User addUser(User user);

    User login(String name,String password);

    User getById(int id);

    void deleteById(int id) throws UserNotFoundException;

    User updateUser(int id, User user);

    User findByName(String name);

    User findByEmail(String email);

    User updatePassword(int id, String password);

    long getUsersCount();

    List<User> getAllUsersSorted();
}
