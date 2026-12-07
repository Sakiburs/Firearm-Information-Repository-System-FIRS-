package com.firs.project.service;

import com.firs.project.model.User;
import com.firs.project.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AuthService authService;

    @Test
    void loginReturnsUserWhenCredentialsMatch() {
        User user = new User();
        user.setEmail("customer@test.com");
        user.setPassword("test123");
        when(userRepository.findByEmail("customer@test.com")).thenReturn(Optional.of(user));

        User result = authService.login("customer@test.com", "test123");

        assertSame(user, result);
    }

    @Test
    void loginReturnsNullWhenPasswordIsIncorrect() {
        User user = new User();
        user.setEmail("customer@test.com");
        user.setPassword("test123");
        when(userRepository.findByEmail("customer@test.com")).thenReturn(Optional.of(user));

        assertNull(authService.login("customer@test.com", "wrong"));
    }

    @Test
    void loginReturnsNullWhenEmailDoesNotExist() {
        when(userRepository.findByEmail("missing@test.com")).thenReturn(Optional.empty());

        assertNull(authService.login("missing@test.com", "test123"));
    }
}
