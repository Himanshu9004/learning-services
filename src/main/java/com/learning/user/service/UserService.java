package com.learning.user.service;

import com.learning.user.dto.*;
import com.learning.user.entity.*;
import com.learning.user.repository.*;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserProfileRepository profileRepository;
    private final UserAddressRepository addressRepository;

    public UserService(UserRepository userRepository, UserProfileRepository profileRepository, UserAddressRepository addressRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.addressRepository = addressRepository;
    }

    // User CRUD
    public UserResponse createUser(UserRequest req) {
        if (req.getMobile() == null || req.getMobile().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "mobile required");
        if (userRepository.existsByMobile(req.getMobile())) throw new ResponseStatusException(HttpStatus.CONFLICT, "mobile already exists");
        if (req.getEmail() != null && userRepository.existsByEmail(req.getEmail())) throw new ResponseStatusException(HttpStatus.CONFLICT, "email already exists");

        UserEntity e = new UserEntity();
        BeanUtils.copyProperties(req, e);
        e.setIsActive(true);
        e.setCreatedAt(LocalDateTime.now());
        e.setUpdatedAt(LocalDateTime.now());
        UserEntity saved = userRepository.save(e);
        return entityToResponse(saved);
    }

    public UserResponse getUser(Integer id) {
        UserEntity e = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
        return entityToResponse(e);
    }

    public List<UserResponse> listAll() {
        return userRepository.findAll().stream().map(this::entityToResponse).collect(Collectors.toList());
    }

    public UserResponse updateUser(Integer id, UserRequest req) {
        UserEntity e = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
        if (req.getMobile() != null && !req.getMobile().equals(e.getMobile())) {
            if (userRepository.existsByMobile(req.getMobile())) throw new ResponseStatusException(HttpStatus.CONFLICT, "mobile already exists");
            e.setMobile(req.getMobile());
        }
        if (req.getEmail() != null && !req.getEmail().equals(e.getEmail())) {
            if (userRepository.existsByEmail(req.getEmail())) throw new ResponseStatusException(HttpStatus.CONFLICT, "email already exists");
            e.setEmail(req.getEmail());
        }
        e.setUpdatedAt(LocalDateTime.now());
        UserEntity saved = userRepository.save(e);
        return entityToResponse(saved);
    }

    public void deleteUser(Integer id) {
        if (!userRepository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found");
        userRepository.deleteById(id);
    }

    // Profile
    public ProfileResponse createOrUpdateProfile(ProfileRequest req) {
        if (req.getUserId() == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId required");
        UserEntity user = userRepository.findById(req.getUserId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
        UserProfileEntity entity = profileRepository.findByUserId(req.getUserId()).orElseGet(() -> {
            UserProfileEntity p = new UserProfileEntity();
            p.setUserId(req.getUserId());
            return p;
        });
        // copy non-null fields
        if (req.getFirstName() != null) entity.setFirstName(req.getFirstName());
        if (req.getLastName() != null) entity.setLastName(req.getLastName());
        if (req.getDisplayName() != null) entity.setDisplayName(req.getDisplayName());
        if (req.getProfilePic() != null) entity.setProfilePic(req.getProfilePic());
        if (req.getBio() != null) entity.setBio(req.getBio());
        if (req.getParams() != null) entity.setParams(req.getParams());
        if (req.getCity() != null) entity.setCity(req.getCity());
        if (req.getState() != null) entity.setState(req.getState());
        if (req.getCountry() != null) entity.setCountry(req.getCountry());
        entity.setUpdatedAt(LocalDateTime.now());
        UserProfileEntity saved = profileRepository.save(entity);

        // update user display name / email / mobile in user table if provided
        boolean userUpdated = false;
        if (req.getDisplayName() != null) { user.setDisplayName(req.getDisplayName()); userUpdated = true; }
        if (req.getFirstName() != null || req.getLastName() != null) {
            // update displayName if not explicitly provided
            if (req.getDisplayName() == null) {
                String combined = ((req.getFirstName() != null ? req.getFirstName() : "") + " " + (req.getLastName() != null ? req.getLastName() : "")).trim();
                if (!combined.isBlank()) { user.setDisplayName(combined); userUpdated = true; }
            } else {
                userUpdated = true;
            }
        }
        if (userUpdated) { user.setUpdatedAt(LocalDateTime.now()); userRepository.save(user); }

        ProfileResponse resp = new ProfileResponse();
        BeanUtils.copyProperties(saved, resp);
        return resp;
    }

    public ProfileResponse getProfile(Integer userId) {
        UserProfileEntity e = profileRepository.findByUserId(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "profile not found"));
        ProfileResponse r = new ProfileResponse();
        BeanUtils.copyProperties(e, r);
        return r;
    }

    // Addresses
    public AddressResponse addAddress(AddressRequest req) {
        if (req.getUserId() == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId required");
        userRepository.findById(req.getUserId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
        UserAddressEntity e = new UserAddressEntity();
        BeanUtils.copyProperties(req, e);
        e.setCreatedAt(LocalDateTime.now());
        e.setUpdatedAt(LocalDateTime.now());
        UserAddressEntity saved = addressRepository.save(e);
        AddressResponse r = new AddressResponse();
        BeanUtils.copyProperties(saved, r);
        return r;
    }

    public List<AddressResponse> listAddresses(Integer userId) {
        return addressRepository.findByUserId(userId).stream().map(e -> {
            AddressResponse r = new AddressResponse();
            BeanUtils.copyProperties(e, r);
            return r;
        }).collect(Collectors.toList());
    }

    public void deleteAddress(Integer id) {
        if (!addressRepository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "address not found");
        addressRepository.deleteById(id);
    }

    private UserResponse entityToResponse(UserEntity e) {
        UserResponse r = new UserResponse();
        BeanUtils.copyProperties(e, r);
        return r;
    }
}

