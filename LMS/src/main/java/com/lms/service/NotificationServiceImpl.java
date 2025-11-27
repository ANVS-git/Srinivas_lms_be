package com.lms.service;

import com.lms.entity.Notification;
import com.lms.entity.User;
import com.lms.exceptions.UserNotFoundException;
import com.lms.repository.NotificationRepository;
import com.lms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService{
    private final UserRepository userRepository;
    private final NotificationRepository notificationRepository;

    @Override
    public Notification sendNotification(Long userId, String message) {
        Optional<User> optional=userRepository.findById(userId);
        if(optional.isEmpty()){
            throw new UserNotFoundException();
        }
        Notification notification=new Notification();
        notification.setUser(optional.get());
        notification.setMessage(message);
        notification.setCreatedAt(LocalDateTime.now());
        return notificationRepository.save(notification);
    }

    @Override
    public List<Notification> getNotificationsForUser(Long userId) {
        Optional<User> optional=userRepository.findById(userId);
        if(optional.isEmpty()){
            throw new UserNotFoundException();
        }
        return notificationRepository.findByUserOrderByCreatedAtDesc(optional.get());
    }
}
