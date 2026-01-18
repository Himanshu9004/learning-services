package com.learning.user.controller;

import com.learning.user.dto.*;
import com.learning.user.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService service;

    public RoleController(RoleService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<RoleResponse> createRole(@RequestBody RoleRequest req) {
        return ResponseEntity.ok(service.createRole(req));
    }

    @GetMapping
    public ResponseEntity<List<RoleResponse>> listRoles() {
        return ResponseEntity.ok(service.listRoles());
    }

    @PostMapping("/users/{userId}")
    public ResponseEntity<Void> assignRole(@PathVariable Integer userId, @RequestBody AssignRoleRequest req) {
        service.assignRole(userId, req);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/users/{userId}/{roleId}")
    public ResponseEntity<Void> unassignRole(@PathVariable Integer userId, @PathVariable Integer roleId) {
        service.unassignRole(userId, roleId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<RoleResponse>> listUserRoles(@PathVariable Integer userId) {
        return ResponseEntity.ok(service.listUserRoles(userId));
    }
}

