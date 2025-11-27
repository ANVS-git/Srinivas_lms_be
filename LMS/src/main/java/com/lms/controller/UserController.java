package com.lms.controller;

import com.lms.dto.SuccessResponse;
import com.lms.dto.UserDto;
import com.lms.dto.UserProfileUpdateDto;
import com.lms.entity.User;
import com.lms.mapper.UserMapper;
import com.lms.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static com.lms.mapper.UserMapper.toDto;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/ByUsername")
    public ResponseEntity<SuccessResponse<UserDto>> findByUsername(@RequestParam String username){
        User user=userService.findByUsername(username);
        UserDto finalDto=toDto(user);
        return new ResponseEntity<>(new SuccessResponse<UserDto>(HttpStatus.OK.value(),"Found successfully!...from success response",finalDto),HttpStatus.OK);
    }

    @GetMapping("/getAll")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<List<UserDto>>> getAllUsers(){
        List<User> list=userService.getAllUsers();
        List<UserDto> finalListDto=list.stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(new SuccessResponse<List<UserDto>>(HttpStatus.OK.value(),"Found successfully!...from success response",finalListDto),HttpStatus.OK);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<SuccessResponse<UserDto>> getUserById(@PathVariable Long id){
        User user=userService.getUserById(id);
        UserDto dto=toDto(user);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Fetched user successfully!... from success response",dto),HttpStatus.OK);
    }

    @PutMapping("/updateUser/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<User>> updateUser(@PathVariable Long id, @Valid @RequestBody UserProfileUpdateDto dto) {
        User user=userService.updateUser(id,dto);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "User updated successfully!...from success response",user),HttpStatus.OK);
    }
}
