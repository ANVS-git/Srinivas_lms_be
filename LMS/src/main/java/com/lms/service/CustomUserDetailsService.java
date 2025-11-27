package com.lms.service;

import com.lms.entity.User;
import com.lms.exceptions.UserNotFoundException;
import com.lms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
         Optional<User> optional=userRepo.findByUsername(username);
         if(optional.isEmpty()){
             throw new UserNotFoundException();
         }
         User user=optional.get();

         String role=user.getRole();
         if(!role.startsWith("ROLE_")){
             role="ROLE_"+role;
         }

         return org.springframework.security.core.userdetails.User
                 .withUsername(user.getUsername())
                 .password(user.getPassword())
                 .authorities(role)
                 .build();
    }
}
