package com.example.spring_rest.dao;

import com.example.spring_rest.entity.User;
import com.example.spring_rest.exception.DuplicateException;
import com.example.spring_rest.exception.GenericException;
import com.example.spring_rest.exception.UserNotFoundException;
import com.example.spring_rest.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User addUser(User user) {
        if (userRepository.existsByName(user.getName()))
            throw new DuplicateException("Name already belongs to another user");
        if (userRepository.existsByEmail(user.getEmail()))
            throw new DuplicateException("Email already belongs to another user");
        return userRepository.save(user);
    }

    @Override
    public User login(String name, String password) {
        User user = userRepository.findByName(name).orElseThrow(() -> new UserNotFoundException("No user exist with this username"));
        if (!user.getPassword().equals(password))
            throw new GenericException("Password did not match");
        return user;
    }

    @Override
    public User findById(int id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("No User exists with this id : " + id));
    }

    @Override
    public void deleteById(int id) {
        if (!userRepository.existsById(id))
            throw new UserNotFoundException();
        userRepository.deleteById(id);
    }

    @Override
    @Transactional
    public User updateUser(int id, User newUser) {
        User exists = findById(id);
        exists.setEmail(newUser.getEmail() == null ? exists.getEmail() : newUser.getEmail());
        exists.setName(newUser.getName() == null ? exists.getName() : newUser.getName());
        exists.setPassword(newUser.getPassword() == null ? exists.getPassword() : newUser.getPassword());
        return exists;
    }

    @Override
    public User findByName(String name) {
        return userRepository.findByName(name).orElseThrow(UserNotFoundException::new);
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(UserNotFoundException::new);
    }

    @Override
    @Transactional
    public User updatePassword(int id, String password) {
        User exists = findById(id);
        exists.setPassword(password);
        return exists;
    }

    @Override
    public long getUsersCount() {
        return userRepository.count();
    }

    @Override
    public List<User> getAllUsersSorted() {
        List<User> users = userRepository.findAll();
        return users.stream().sorted(Comparator.comparing(User::getName)).toList();
    }
}
