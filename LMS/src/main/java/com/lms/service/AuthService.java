package com.lms.service;

import com.lms.dto.LoginRequestDto;
import com.lms.dto.SuccessResponse;
import com.lms.entity.User;

public interface AuthService {
      User register(User user);
      User login(String username,String password);
}
