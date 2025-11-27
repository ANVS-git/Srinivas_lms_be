package com.lms.controller;

import com.lms.dto.LoginRequestDto;
import com.lms.dto.SuccessResponse;
import com.lms.dto.UserDto;
import com.lms.entity.User;
import com.lms.security.JwtUtil;
import com.lms.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


import java.util.HashMap;
import java.util.Map;

import static com.lms.mapper.UserMapper.toEntity;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class AuthController {
    private final AuthService authService;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<SuccessResponse<String>> register(@RequestBody UserDto dto) {
        User user=toEntity(dto);
        authService.register(user);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Registered Successfully!... from success response","Registration done!"),HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<SuccessResponse<Map<String,Object>>> login(@RequestBody LoginRequestDto dto){
        User user=authService.login(dto.getUsername(),dto.getPassword());
        String token=jwtUtil.generateToken(user.getUsername(),user.getRole());

        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("User", user);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Login successfull!...",response),HttpStatus.OK);
    }

}
