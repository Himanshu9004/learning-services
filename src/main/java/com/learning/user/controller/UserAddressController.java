package com.learning.user.controller;

import com.learning.user.dto.AddressRequest;
import com.learning.user.dto.AddressResponse;
import com.learning.user.service.UserAddressService;
import com.learning.user.service.UserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "User Address API", description = "API for managing user addresses")
@RestController
@RequestMapping("/api/user/address")
@RequiredArgsConstructor
public class UserAddressController {

    private final UserAddressService userAddressService;

    @Operation(summary = "Create or update a user address")
    @PostMapping
    public ResponseEntity<AddressResponse> createOrUpdateAddress(@RequestBody AddressRequest request) {
        return ResponseEntity.ok(userAddressService.createOrUpdateAddress(request));
    }

    @Operation(summary = "Get user addresses by user ID")
    @GetMapping("/{userId}")
    public ResponseEntity<List<AddressResponse>> getAddresses(@PathVariable String userId) {
        return ResponseEntity.ok(userAddressService.getAddresses(userId));
    }

    @Operation(summary = "Delete a user address by address ID")
    @DeleteMapping("/{addressId}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Integer addressId) {
        userAddressService.deleteAddress(addressId);
        return ResponseEntity.noContent().build();
    }
}
