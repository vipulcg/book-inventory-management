package com.example.BookInventory.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.BookInventory.entity.PermRole;

@FeignClient(name = "roleservice", fallback = RoleClientFallback.class)
public interface RoleClient {
    @GetMapping("/api/permrole/{roleNumber}")
    PermRole getRole(@PathVariable int roleNumber);

    @PutMapping("/api/permrole/update/permrole/{roleNumber}")
    PermRole updateRole(@PathVariable int roleNumber, @RequestBody PermRole role);
}