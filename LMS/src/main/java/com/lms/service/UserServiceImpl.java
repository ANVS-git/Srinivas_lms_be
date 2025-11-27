package com.lms.service;

import com.lms.dto.UserProfileUpdateDto;
import com.lms.entity.User;
import com.lms.exceptions.UserNotFoundException;
import com.lms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    UserRepository userRepo;


    @Override
    public User findByUsername(String username) {
        Optional<User> optional=userRepo.findByUsername(username);
        if(optional.isEmpty()){
            throw new UserNotFoundException();
        }
        return optional.get();
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public User getUserById(Long id) {
        Optional<User> optional=userRepo.findById(id);
        if(optional.isEmpty()){
            throw new UserNotFoundException();
        }
        return optional.get();
    }

    @Override
    public User updateUser(Long id, UserProfileUpdateDto dto) {
        Optional<User> optional=userRepo.findById(id);
        if(optional.isEmpty()){
            throw new UserNotFoundException();
        }
        User existedUser=optional.get();
        existedUser.setFirstName(dto.getFirstName());
        existedUser.setLastName(dto.getLastName());
        existedUser.setPhoneNumber(dto.getPhoneNumber());
        existedUser.setHouseNo(dto.getHouseNo());
        existedUser.setStreet(dto.getStreet());
        existedUser.setCity(dto.getCity());
        existedUser.setState(dto.getState());
        existedUser.setPostalCode(dto.getPostalCode());
        existedUser.setCountry(dto.getCountry());
        return userRepo.save(existedUser);
    }
}