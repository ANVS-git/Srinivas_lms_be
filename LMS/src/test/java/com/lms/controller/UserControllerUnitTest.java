package com.lms.controller;

import com.lms.dto.SuccessResponse;
import com.lms.dto.UserDto;
import com.lms.dto.UserProfileUpdateDto;
import com.lms.entity.User;
import com.lms.service.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class UserControllerUnitTest {
    @Mock
    private UserServiceImpl userService;

    @InjectMocks
    private UserController userController;

    private User user;

    @BeforeEach
    void setup(){
        MockitoAnnotations.openMocks(this);
        user=new User();
        user.setId(1L);
        user.setUsername("vasu");
        user.setFirstName("ANV");
        user.setLastName("Srinivas");
        user.setCity("vijayawada");
    }

    @Test
    void testFindByUsername_Success(){
        when(userService.findByUsername("vasu")).thenReturn(user);

        ResponseEntity<SuccessResponse<UserDto>> response=userController.findByUsername("vasu");

        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals("vasu",response.getBody().getData().getUsername());

        verify(userService,times(1)).findByUsername("vasu");
    }

    @Test
    void testGetAllUsers_Success(){
        User user2=new User();
        user2.setUsername("sekhar");
        user2.setFirstName("Sekhar");
        user2.setLastName("Babu");
        user2.setCity("Kurnool");

        when(userService.getAllUsers()).thenReturn(Arrays.asList(user,user2));

        ResponseEntity<SuccessResponse<List<UserDto>>> response=userController.getAllUsers();

        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(2,response.getBody().getData().size());
        assertEquals("Found successfully!...from success response", response.getBody().getMessage());

        verify(userService,times(1)).getAllUsers();
    }

    @Test
    void testGetUserById_Success(){
        when(userService.getUserById(1L)).thenReturn(user);

        ResponseEntity<SuccessResponse<UserDto>> response=userController.getUserById(1L);

        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals("vasu",response.getBody().getData().getUsername());
        assertEquals("Fetched user successfully!... from success response", response.getBody().getMessage());

        verify(userService,times(1)).getUserById(1L);
    }

    @Test
    void testUpdateUser_Success(){
        UserProfileUpdateDto dto=new UserProfileUpdateDto();
        dto.setFirstName("A");
        dto.setCity("Pune");

        User updatedUser=new User();
        updatedUser.setUsername("vasu");
        updatedUser.setFirstName("A");
        updatedUser.setCity("Pune");

        when(userService.updateUser(eq(1L), any(UserProfileUpdateDto.class))).thenReturn(updatedUser);

        ResponseEntity<SuccessResponse<User>> response=userController.updateUser(1L,dto);

        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals("User updated successfully!...from success response", response.getBody().getMessage());
        assertEquals("A",response.getBody().getData().getFirstName());
        assertEquals("Pune",response.getBody().getData().getCity());

        verify(userService, times(1)).updateUser(eq(1L), any(UserProfileUpdateDto.class));
    }
}