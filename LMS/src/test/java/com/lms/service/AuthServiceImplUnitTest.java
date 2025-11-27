package com.lms.service;

import com.lms.entity.User;
import com.lms.exceptions.UserAlreadyExistsException;
import com.lms.exceptions.UserNotFoundException;
import com.lms.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceImplUnitTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private AuthServiceImpl authService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // ✅ TEST 1: Register success
    @Test
    void testRegister_Success() {
        User user = new User();
        user.setUsername("john");
        user.setPassword("1234");
        user.setRole("USER");

        when(userRepository.findByUsername("john")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("1234")).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User result = authService.register(user);

        assertNotNull(result);
        assertEquals("ROLE_USER", result.getRole());
        assertEquals("encodedPassword", result.getPassword());

        verify(userRepository).findByUsername("john");
        verify(userRepository).save(any(User.class));
    }

    // ✅ TEST 2: Register - user already exists
    @Test
    void testRegister_UserAlreadyExists() {
        User user = new User();
        user.setUsername("existing");
        user.setPassword("pwd");
        user.setRole("USER");

        when(userRepository.findByUsername("existing"))
                .thenReturn(Optional.of(new User()));

        assertThrows(UserAlreadyExistsException.class, () -> authService.register(user));

        verify(userRepository, never()).save(any(User.class));
    }

    // ✅ TEST 3: Login success
    @Test
    void testLogin_Success() {
        User user = new User();
        user.setUsername("john");
        user.setPassword("encodedPassword");
        user.setRole("ROLE_USER");

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);

        when(userRepository.findByUsername("john")).thenReturn(Optional.of(user));

        User result = authService.login("john", "1234");

        assertEquals(user, result);
        verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(userRepository).findByUsername("john");
    }

    // ✅ TEST 4: Login - user not found
    @Test
    void testLogin_UserNotFound() {
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);

        when(userRepository.findByUsername("ghost")).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> authService.login("ghost", "123"));

        verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(userRepository).findByUsername("ghost");
    }
}