package com.learning.auth.controller;

import com.learning.auth.model.AssignRoleRequest;
import com.learning.auth.model.RoleRequest;
import com.learning.auth.model.RoleResponse;
import com.learning.auth.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Role API", description = "API for managing roles and role assignments")
@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService service;

    public RoleController(RoleService service) { this.service = service; }

    @Operation(summary = "Create a new role")
    @PostMapping
    public ResponseEntity<RoleResponse> createRole(@RequestBody RoleRequest req) {
        return ResponseEntity.ok(service.createRole(req));
    }

    @Operation(summary = "List all roles")
    @GetMapping
    public ResponseEntity<List<RoleResponse>> listRoles() {
        return ResponseEntity.ok(service.listRoles());
    }

    @Operation(summary = "Assign a role to a user")
    @PostMapping("/assign/{userId}")
    public ResponseEntity<Void> assignRole(@PathVariable String userId, @RequestBody AssignRoleRequest req) {
        service.assignRole(userId, req);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Unassign a role from a user")
    @DeleteMapping("/unassign/{userId}/{roleId}")
    public ResponseEntity<Void> unassignRole(@PathVariable String userId, @PathVariable Integer roleId) {
        service.unassignRole(userId, roleId);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "List roles assigned to a user")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RoleResponse>> listUserRoles(@PathVariable String userId) {
        return ResponseEntity.ok(service.listUserRoles(userId));
    }
}
