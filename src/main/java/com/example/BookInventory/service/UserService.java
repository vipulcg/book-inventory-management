package com.example.BookInventory.service;

import org.springframework.stereotype.Service;

import com.example.BookInventory.dto.UserDTO;
import com.example.BookInventory.entity.User;
import com.example.BookInventory.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public UserDTO createUser(UserDTO dto) {
        User user = mapToEntity(dto);
        return mapToDTO(repo.save(user));
    }

    public UserDTO getUserById(Integer userId) {
        return repo.findById(userId).map(this::mapToDTO).orElse(null);
    }

    public UserDTO updateUser(Integer userId, UserDTO dto) {
        return repo.findById(userId).map(existing -> {
            existing.setFirstName(dto.getFirstName());
            existing.setLastName(dto.getLastName());
            existing.setPhoneNumber(dto.getPhoneNumber());
            existing.setUserName(dto.getUserName());
            existing.setPassword(dto.getPassword());
            existing.setRoleNumber(dto.getRoleNumber());
            return mapToDTO(repo.save(existing));
        }).orElse(null);
    }

    public boolean deleteUser(Integer userId) {
        if (userId == null) return false;
        if (repo.existsById(userId)) {
            repo.deleteById(userId);
            return true;
        }
        return false;
    }

    private User mapToEntity(UserDTO dto) {
        return new User(dto.getUserId(), dto.getLastName(), dto.getFirstName(),
                dto.getPhoneNumber(), dto.getUserName(), dto.getPassword(), dto.getRoleNumber());
    }

    private UserDTO mapToDTO(User user) {
        return new UserDTO(user.getUserId(), user.getLastName(), user.getFirstName(),
                user.getPhoneNumber(), user.getUserName(), user.getPassword(), user.getRoleNumber());
    }
}