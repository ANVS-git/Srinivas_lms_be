package com.lms.controller;

import com.lms.dto.NotificationRequestDto;
import com.lms.dto.SuccessResponse;
import com.lms.entity.Notification;
import com.lms.service.NotificationService;
import com.sun.net.httpserver.Authenticator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notification")
@RequiredArgsConstructor
@EnableMethodSecurity
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class NotificationController {
    private final NotificationService notificationService;

    @PostMapping("/send")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<SuccessResponse<Notification>> sendNotification(@RequestBody NotificationRequestDto dto){
        Notification notification= notificationService.sendNotification(dto.getUserId(), dto.getMessage());
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Notification sent !...from success response",notification),HttpStatus.OK);
    }

    @GetMapping("/getNotifications/{userId}")
    public ResponseEntity<SuccessResponse<List<Notification>>> getNotificationsForUser(@PathVariable Long userId){
        List<Notification> list=notificationService.getNotificationsForUser(userId);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Notifications fetched successfully!... from success response",list),HttpStatus.OK);
    }
}
