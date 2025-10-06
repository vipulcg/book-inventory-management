package com.example.BookInventory.controller;

import com.example.BookInventory.entity.PermRole;
import com.example.BookInventory.repository.RoleRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/permrole")
public class RoleController {

    private final RoleRepository roleRepository;

    public RoleController(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @GetMapping("/{roleNumber}")
    public PermRole getRole(@PathVariable int roleNumber) {
        return roleRepository.findById(roleNumber)
                .orElse(new PermRole(roleNumber, "UNKNOWN"));
    }

    @PutMapping("/update/permrole/{roleNumber}")
    public PermRole updateRole(@PathVariable int roleNumber, @RequestBody PermRole role) {
        role.setRoleNumber(roleNumber);
        return roleRepository.save(role);
    }
}