package com.example.userservice.service;

import com.example.userservice.dto.UserDTO;
import java.util.List;

public interface UserService {

    UserDTO createUser(UserDTO dto);
    UserDTO getUserById(Integer userId);
    List<UserDTO> getAllUsers();
    UserDTO updatePhoneNumber(Integer userId, String phoneNumber);
    UserDTO updateFirstName(Integer userId, String firstName);
    UserDTO updateLastName(Integer userId, String lastName);
}