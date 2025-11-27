package com.lms.service;

import com.lms.dto.UserProfileUpdateDto;
import com.lms.entity.User;
import com.lms.exceptions.UserNotFoundException;
import com.lms.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceImplUnitTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;


    @BeforeEach
    void setup(){
        MockitoAnnotations.openMocks(this);
        user=new User();
        user.setId(1L);
        user.setUsername("john");
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setPhoneNumber("1234567890");
    }

    @Test
    void testFindByUsername_Success(){
        when(userRepository.findByUsername("john")).thenReturn(Optional.of(user));

        User result=userService.findByUsername("john");

        assertNotNull(result);
        assertEquals("john",user.getUsername());
        verify(userRepository,times(1)).findByUsername("john");
    }

    //negative
    @Test
    void testFindByUsername_NotFound(){
        when(userRepository.findByUsername("ghost")).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class,()->userService.findByUsername("ghost"));
        verify(userRepository,times(1)).findByUsername("ghost");
    }

    @Test
    void testGetAllUsers_Success(){
        User user2=new User();
        user.setUsername("vasu");
        user.setFirstName("ANV");
        user.setLastName("Srinivas");

        when(userRepository.findAll()).thenReturn(Arrays.asList(user,user2));

        List<User> users=userService.getAllUsers();

        assertEquals(2,users.size());
        verify(userRepository,times(1)).findAll();
    }

    @Test
    void testGetUserById_Success(){
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result=userService.getUserById(1L);

        assertEquals("john",result.getUsername());
        verify(userRepository,times(1)).findById(1L);
    }

    //negative
    @Test
    void testGetUserById_NotFound(){
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class,()->userService.getUserById(99L));
        verify(userRepository,times(1)).findById(99L);
    }


    @Test
    void testUpdateUser_Success(){
        when(userRepository.findById(2L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        UserProfileUpdateDto dto=new UserProfileUpdateDto();
        dto.setFirstName("ANV");
        dto.setLastName("Srinivas");
        dto.setCity("vijayawada");
        dto.setState("AndhraPradesh");
        dto.setCountry("India");
        dto.setPhoneNumber("0987654321");

        User result=userService.updateUser(2L,dto);

        assertEquals("vijayawada",result.getCity());
        assertEquals("AndhraPradesh",result.getState());
        assertEquals("India",result.getCountry());
        assertEquals("0987654321",result.getPhoneNumber());
        assertEquals("ANV",result.getFirstName());
        assertEquals("Srinivas",result.getLastName());

        verify(userRepository).findById(2L);
        verify(userRepository).save(any(User.class));
    }

    @Test
    void testUpdateUser_NotFound(){
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        UserProfileUpdateDto dto=new UserProfileUpdateDto();
        dto.setFirstName("vasu");

        assertThrows(UserNotFoundException.class,() -> userService.updateUser(99L,dto));
        verify(userRepository,never()).save(any(User.class));
    }

}