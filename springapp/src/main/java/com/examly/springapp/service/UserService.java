package com.examly.springapp.service;

import com.examly.springapp.model.User;
import java.util.List;

public interface UserService {

    User addUser(User u);

    List<User> getAllUsers();

    User getUserById(int id);

    User updateUser(int id, User u);

    List<User> getUsersByRole(String role);

    List<User> getUserByUsernameAndRole(String username, String role);
}
