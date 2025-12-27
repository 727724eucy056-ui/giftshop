package com.examly.springapp.controller;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public ResponseEntity<User> add(@RequestBody User u) {
        return new ResponseEntity<>(service.addUser(u), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> all() {
        return ResponseEntity.ok(service.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> get(@PathVariable int id) {
        User user = service.getUserById(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable int id,
                                       @RequestBody User u) {
        return ResponseEntity.ok(service.updateUser(id, u));
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<?> role(@PathVariable String role) {
        List<User> list = service.getUsersByRole(role);
        if (list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No users found with role: " + role);
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/username/{u}/role/{r}")
    public ResponseEntity<List<User>> ur(@PathVariable String u,
                                         @PathVariable String r) {
        return ResponseEntity.ok(service.getUserByUsernameAndRole(u, r));
    }
}

