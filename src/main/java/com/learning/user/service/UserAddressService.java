package com.learning.user.service;

import com.learning.user.dto.AddressRequest;
import com.learning.user.dto.AddressResponse;
import com.learning.user.entity.UserAddressEntity;
import com.learning.user.repository.UserAddressRepository;
import com.learning.user.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class UserAddressService {

    private final UserAddressRepository addressRepository;
    private final UserProfileRepository profileRepository;

    public AddressResponse createOrUpdateAddress(AddressRequest request) {
        validateUserProfile(request.getUserId());
        UserAddressEntity entity = new UserAddressEntity();
        BeanUtils.copyProperties(request, entity);
        UserAddressEntity savedEntity = addressRepository.save(entity);
        AddressResponse response = new AddressResponse();
        BeanUtils.copyProperties(savedEntity, response);
        return response;
    }

    public List<AddressResponse> getAddresses(String userId) {
        validateUserProfile(userId);
        return addressRepository.findByUserId(userId).stream().map(entity -> {
            AddressResponse response = new AddressResponse();
            BeanUtils.copyProperties(entity, response);
            return response;
        }).collect(Collectors.toList());
    }

    public void deleteAddress(Integer addressId) {
        UserAddressEntity entity = addressRepository.findById(addressId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Address not found"));
        validateUserProfile(entity.getUserId());
        addressRepository.deleteById(addressId);
    }

    private void validateUserProfile(String userId) {
        profileRepository.findByUserId(userId).filter(profile -> Boolean.TRUE.equals(profile.getIsActive()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "User profile does not exist or is not active"));
    }
}
