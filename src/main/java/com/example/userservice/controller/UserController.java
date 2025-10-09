package com.example.userservice.controller;

import com.example.userservice.dto.UserDTO;
import com.example.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/post")
    public ResponseEntity<Map<String, Object>> createUser(@Valid @RequestBody UserDTO dto) {
        UserDTO saved = userService.createUser(dto);
        Map<String, Object> response = new HashMap<>();
        response.put("code", "POSTSUCCESS");
        response.put("message", "User added successfully");
        response.put("data", saved);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Integer userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PutMapping("/update/phonenumber/{userId}")
    public ResponseEntity<UserDTO> updatePhone(@PathVariable Integer userId,
                                               @RequestParam String phoneNumber) {
        return ResponseEntity.ok(userService.updatePhoneNumber(userId, phoneNumber));
    }

    @PutMapping("/update/firstname/{userId}")
    public ResponseEntity<UserDTO> updateFirstName(@PathVariable Integer userId,
                                                   @RequestParam String firstName) {
        return ResponseEntity.ok(userService.updateFirstName(userId, firstName));
    }

    @PutMapping("/update/lastname/{userId}")
    public ResponseEntity<UserDTO> updateLastName(@PathVariable Integer userId,
                                                  @RequestParam String lastName) {
        return ResponseEntity.ok(userService.updateLastName(userId, lastName));
    }
}