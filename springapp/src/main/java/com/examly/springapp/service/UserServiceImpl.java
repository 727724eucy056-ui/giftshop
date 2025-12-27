package com.examly.springapp.service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo repo;

    @Override
    public User addUser(User u) {
        return repo.save(u);
    }

    @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    @Override
    public User getUserById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public User updateUser(int id, User u) {
        u.setId(id);
        return repo.save(u);
    }

    @Override
    public List<User> getUsersByRole(String role) {
        return repo.findUsersByRole(role);
    }

    @Override
    public List<User> getUserByUsernameAndRole(String username, String role) {
        return repo.findByUsernameAndRole(username, role);
    }
}
