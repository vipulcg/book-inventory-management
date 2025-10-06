package com.example.BookInventory.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PermRole {

    @Id
    private int roleNumber;
    private String roleName;

    public PermRole() {}

    public PermRole(int roleNumber, String roleName) {
        this.roleNumber = roleNumber;
        this.roleName = roleName;
    }

    public int getRoleNumber() {
        return roleNumber;
    }

    public void setRoleNumber(int roleNumber) {
        this.roleNumber = roleNumber;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}