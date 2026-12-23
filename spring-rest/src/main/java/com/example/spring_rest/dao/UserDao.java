package com.example.spring_rest.dao;

import com.example.spring_rest.entity.User;
import com.example.spring_rest.exception.DuplicateException;
import com.example.spring_rest.exception.GenericException;
import com.example.spring_rest.exception.UserNotFoundException;

import java.util.List;

public interface UserDao {

    User addUser(User user);

    User login(String name, String password);

    User findById(int id) throws UserNotFoundException;

    void deleteById(int id);

    User updateUser(int id, User user);

    User findByName(String name);

    User findByEmail(String email);

    User updatePassword(int id, String password);

    long getUsersCount();

    List<User> getAllUsersSorted();
}
