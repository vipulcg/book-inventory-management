package com.example.BookInventory.feign;

import org.springframework.stereotype.Component;

import com.example.BookInventory.entity.PermRole;

@Component
public class RoleClientFallback implements RoleClient {
    @Override
    public PermRole getRole(int roleNumber) {
        return new PermRole(roleNumber, "DEFAULT_ROLE");
    }

    @Override
    public PermRole updateRole(int roleNumber, PermRole role) {
        return role;
    }
}