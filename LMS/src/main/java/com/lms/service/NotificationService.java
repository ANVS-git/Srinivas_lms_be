package com.lms.service;

import com.lms.entity.Notification;

import java.util.List;

public interface NotificationService {
    Notification sendNotification(Long userId, String message);
    List<Notification> getNotificationsForUser(Long userId);
}
