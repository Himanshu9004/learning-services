package com.learning.auth.service;

import com.learning.auth.model.AssignRoleRequest;
import com.learning.auth.model.RoleRequest;
import com.learning.auth.model.RoleResponse;
import com.learning.auth.dao.entity.RoleEntity;
import com.learning.auth.dao.entity.UserRoleEntity;
import com.learning.auth.dao.repository.RoleRepository;
import com.learning.auth.dao.repository.UserRoleRepository;
import com.learning.auth.dao.repository.UserLoginRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class RoleService {

    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final UserLoginRepository userRepository;

    public RoleResponse createRole(RoleRequest req) {
        if (req.getName() == null || req.getName().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name required");
        if (roleRepository.findByName(req.getName()).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT, "role exists");
        RoleEntity e = new RoleEntity();
        BeanUtils.copyProperties(req, e);
        e.setCreatedAt(LocalDateTime.now());
        RoleEntity saved = roleRepository.save(e);
        RoleResponse r = new RoleResponse();
        BeanUtils.copyProperties(saved, r);
        return r;
    }

    public List<RoleResponse> listRoles() {
        return roleRepository.findAll().stream().map(e -> {
            RoleResponse r = new RoleResponse();
            BeanUtils.copyProperties(e, r);
            return r;
        }).collect(Collectors.toList());
    }

    public void assignRole(String userId, AssignRoleRequest req) {
        if (userRepository.existsByUserId(userId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found");
        RoleEntity role = roleRepository.findById(req.getRoleId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "role not found"));
        if (userRoleRepository.findByUserIdAndRoleId(userId, role.getId()).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT, "role already assigned");
        UserRoleEntity ur = new UserRoleEntity();
        ur.setUserId(userId);
        ur.setRoleId(role.getId());
        ur.setAssignedAt(LocalDateTime.now());
        userRoleRepository.save(ur);
    }

    public void unassignRole(String userId, Integer roleId) {
        UserRoleEntity ur = userRoleRepository.findByUserIdAndRoleId(userId, roleId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "assignment not found"));
        userRoleRepository.delete(ur);
    }

    public List<RoleResponse> listUserRoles(String userId) {
        if (userRepository.existsByUserId(userId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found");
        return userRoleRepository.findByUserId(userId).stream().map(ur -> {
            RoleEntity r = roleRepository.findById(ur.getRoleId()).orElse(null);
            RoleResponse rr = new RoleResponse();
            if (r != null) BeanUtils.copyProperties(r, rr);
            return rr;
        }).collect(Collectors.toList());
    }
}
