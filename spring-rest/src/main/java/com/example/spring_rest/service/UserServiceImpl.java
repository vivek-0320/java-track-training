package com.example.spring_rest.service;

import com.example.spring_rest.entity.User;
import com.example.spring_rest.dao.UserDao;
import com.example.spring_rest.exception.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    public User addUser(User user) {
        return userDao.addUser(user);
    }

    @Override
    public User login(String name, String password) {
        return userDao.login(name, password);
    }

    @Override
    public User getById(int id) {
        return userDao.findById(id);
    }

    @Override
    public void deleteById(int id) throws UserNotFoundException {
        userDao.deleteById(id);
    }

    @Override
    public User updateUser(int id, User user) {
        return userDao.updateUser(id,user);
    }

    @Override
    public User findByName(String name) {
        return userDao.findByName(name);
    }

    @Override
    public User findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    @Override
    public User updatePassword(int id, String password) {
        return userDao.updatePassword(id,password);
    }

    @Override
    public long getUsersCount() {
        return userDao.getUsersCount();
    }

    @Override
    public List<User> getAllUsersSorted() {
        return userDao.getAllUsersSorted();
    }
}
