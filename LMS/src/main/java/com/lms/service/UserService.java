package com.lms.service;

import com.lms.dto.UserProfileUpdateDto;
import com.lms.entity.User;

import java.util.List;

public interface UserService {
    User findByUsername(String username);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(Long id, UserProfileUpdateDto dto);
}
