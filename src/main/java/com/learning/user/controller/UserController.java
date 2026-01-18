package com.learning.user.controller;

import com.learning.user.dto.*;
import com.learning.user.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) { this.service = service; }

    // User endpoints
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest req) {
        return ResponseEntity.ok(service.createUser(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getUser(id));
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Integer id, @Valid @RequestBody UserRequest req) {
        return ResponseEntity.ok(service.updateUser(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        service.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    // Profile endpoints
    @PostMapping("/{userId}/profile")
    public ResponseEntity<ProfileResponse> createOrUpdateProfile(@PathVariable Integer userId, @Valid @RequestBody ProfileRequest req) {
        req.setUserId(userId);
        return ResponseEntity.ok(service.createOrUpdateProfile(req));
    }

    @GetMapping("/{userId}/profile")
    public ResponseEntity<ProfileResponse> getProfile(@PathVariable Integer userId) {
        return ResponseEntity.ok(service.getProfile(userId));
    }

    // Address endpoints
    @PostMapping("/{userId}/addresses")
    public ResponseEntity<AddressResponse> addAddress(@PathVariable Integer userId, @Valid @RequestBody AddressRequest req) {
        req.setUserId(userId);
        return ResponseEntity.ok(service.addAddress(req));
    }

    @GetMapping("/{userId}/addresses")
    public ResponseEntity<List<AddressResponse>> listAddresses(@PathVariable Integer userId) {
        return ResponseEntity.ok(service.listAddresses(userId));
    }

    @DeleteMapping("/addresses/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Integer id) {
        service.deleteAddress(id);
        return ResponseEntity.noContent().build();
    }
}
