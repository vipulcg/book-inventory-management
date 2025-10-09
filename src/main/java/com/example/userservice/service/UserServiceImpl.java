package com.example.userservice.service;

import com.example.userservice.dto.UserDTO;
import com.example.userservice.entity.User;
import com.example.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    private UserDTO toDTO(User user) {
        if (user == null) return null;
        return new UserDTO(
            user.getUserID(),
            user.getLastName(),
            user.getFirstName(),
            user.getPhoneNumber(),
            user.getUserName(),
            user.getPassword(),
            user.getRoleNumber()
        );
    }

    private User toEntity(UserDTO dto) {
        if (dto == null) return null;
        return new User(
            dto.getUserID(),
            dto.getLastName(),
            dto.getFirstName(),
            dto.getPhoneNumber(),
            dto.getUserName(),
            dto.getPassword(),
            dto.getRoleNumber()
        );
    }

    @Override
    public UserDTO createUser(UserDTO dto) {
        try {
            // Validate input
            if (dto == null) {
                System.out.println("UserDTO is null");
                return null;
            }

            if (dto.getUserID() == null || dto.getUserName() == null || dto.getRoleNumber() == null) {
                System.out.println("Missing required fields: userID, userName, or roleNumber");
                return null;
            }

            // Restrict roleNumber between 1 and 4
            if (dto.getRoleNumber() < 1 || dto.getRoleNumber() > 4) {
                System.out.println("Invalid roleNumber: must be between 1 and 4");
                return null;
            }

            // Check for duplicate userID
            if (userRepository.existsById(dto.getUserID())) {
                System.out.println("User with ID " + dto.getUserID() + " already exists");
                return null;
            }

            // Convert DTO to Entity and save
            User user = toEntity(dto);
            User saved = userRepository.save(user);

            // Convert back to DTO and return
            return toDTO(saved);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public UserDTO getUserById(Integer userId) {
        try {
            Optional<User> optionalUser = userRepository.findById(userId);
            return optionalUser.map(this::toDTO).orElse(null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<UserDTO> getAllUsers() {
        try {
            List<User> users = userRepository.findAll();
            List<UserDTO> dtos = new ArrayList<>();
            for (User user : users) {
                dtos.add(toDTO(user));
            }
            return dtos;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public UserDTO updatePhoneNumber(Integer userId, String phoneNumber) {
        try {
            Optional<User> optionalUser = userRepository.findById(userId);
            if (optionalUser.isPresent()) {
                User user = optionalUser.get();
                user.setPhoneNumber(phoneNumber);
                return toDTO(userRepository.save(user));
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public UserDTO updateFirstName(Integer userId, String firstName) {
        try {
            Optional<User> optionalUser = userRepository.findById(userId);
            if (optionalUser.isPresent()) {
                User user = optionalUser.get();
                user.setFirstName(firstName);
                return toDTO(userRepository.save(user));
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public UserDTO updateLastName(Integer userId, String lastName) {
        try {
            Optional<User> optionalUser = userRepository.findById(userId);
            if (optionalUser.isPresent()) {
                User user = optionalUser.get();
                user.setLastName(lastName);
                return toDTO(userRepository.save(user));
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}