package com.lms.controller;

import com.lms.dto.LoginRequestDto;
import com.lms.dto.SuccessResponse;
import com.lms.dto.UserDto;
import com.lms.entity.User;
import com.lms.security.JwtUtil;
import com.lms.service.AuthService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthControllerUnitTest {

    @Mock
    private AuthService authService;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private AuthController authController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegister_Success() {
        UserDto userDto = new UserDto();
        userDto.setUsername("testuser");
        userDto.setPassword("password");
        userDto.setRole("USER");

        User user = new User();
        user.setUsername("testuser");
        user.setPassword("password");
        user.setRole("USER");

        when(authService.register(any(User.class))).thenReturn(user);

        ResponseEntity<SuccessResponse<String>> response = authController.register(userDto);

        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("Registered Successfully!... from success response", response.getBody().getMessage());
        verify(authService, times(1)).register(any(User.class));
    }


    @Test
    void testLogin_Success() {
        // Arrange
        LoginRequestDto dto = new LoginRequestDto();
        dto.setUsername("john");
        dto.setPassword("12345");

        User mockUser = new User();
        mockUser.setUsername("john");
        mockUser.setRole("ROLE_USER");

        when(authService.login("john", "12345")).thenReturn(mockUser);
        when(jwtUtil.generateToken("john", "ROLE_USER")).thenReturn("mock-jwt-token");

        ResponseEntity<SuccessResponse<Map<String, Object>>> response = authController.login(dto);

        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("Login successfull!...", response.getBody().getMessage());

        Map<String, Object> data = response.getBody().getData();
        assertEquals("mock-jwt-token", data.get("token"));
        assertEquals(mockUser, data.get("User"));

        verify(authService, times(1)).login("john", "12345");
        verify(jwtUtil, times(1)).generateToken("john", "ROLE_USER");
    }


}