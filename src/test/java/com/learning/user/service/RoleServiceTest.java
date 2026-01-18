package com.learning.user.service;

import com.learning.user.entity.RoleEntity;
import com.learning.user.entity.UserRoleEntity;
import com.learning.user.repository.RoleRepository;
import com.learning.user.repository.UserRepository;
import com.learning.user.repository.UserRoleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class RoleServiceTest {
    private RoleRepository roleRepository;
    private UserRoleRepository userRoleRepository;
    private UserRepository userRepository;
    private RoleService roleService;

    @BeforeEach
    void setup() {
        roleRepository = mock(RoleRepository.class);
        userRoleRepository = mock(UserRoleRepository.class);
        userRepository = mock(UserRepository.class);
        roleService = new RoleService(roleRepository, userRoleRepository, userRepository);
    }

    @Test
    void assignRole_userNotFoundThrows() {
        when(userRepository.existsById(1)).thenReturn(false);
        assertThrows(RuntimeException.class, () -> roleService.assignRole(1, null));
    }
}

