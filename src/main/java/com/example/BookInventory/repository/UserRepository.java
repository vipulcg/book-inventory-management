package com.example.BookInventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookInventory.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {}

