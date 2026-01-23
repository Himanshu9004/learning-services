package com.learning.user.service;

import com.learning.auth.dao.repository.RoleRepository;
import com.learning.auth.dao.repository.UserLoginRepository;
import com.learning.auth.dao.repository.UserRoleRepository;
import com.learning.auth.service.RoleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class RoleServiceTest {
    private RoleService roleService;

    @BeforeEach
    void setup() {
        RoleRepository roleRepository = mock(RoleRepository.class);
        UserRoleRepository userRoleRepository = mock(UserRoleRepository.class);
        UserLoginRepository userRepository = mock(UserLoginRepository.class);
        roleService = new RoleService(roleRepository, userRoleRepository, userRepository);
    }

    @Test
    void assignRole_userNotFoundThrows() {
        UserLoginRepository userRepository = mock(UserLoginRepository.class);
        when(userRepository.existsById(1L)).thenReturn(false);
        assertThrows(RuntimeException.class, () -> roleService.assignRole("2345", null));
    }
}
