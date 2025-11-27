package com.lms.service;

import com.lms.dto.LoginRequestDto;
import com.lms.dto.SuccessResponse;
import com.lms.dto.UserDto;
import com.lms.entity.User;
import com.lms.exceptions.UserAlreadyExistsException;
import com.lms.exceptions.UserNotFoundException;
import com.lms.repository.UserRepository;
import com.lms.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.lms.mapper.UserMapper.toEntity;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    public User register(User user) {
        Optional<User> optional=userRepo.findByUsername(user.getUsername());
        if(optional.isPresent()){
            throw new UserAlreadyExistsException();
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if(!user.getRole().startsWith("ROLE_")){
            user.setRole("ROLE_"+user.getRole().toUpperCase());
        }
        return userRepo.save(user);
    }

    @Override
    public User login(String username,String password) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username,password)
        );

        Optional <User> optional=userRepo.findByUsername(username);
        if(optional.isEmpty()){
            throw new UserNotFoundException();
        }

        return optional.get();
    }
}
