package com.example.BookInventory.repository;

import com.example.BookInventory.entity.PermRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<PermRole, Integer> {}