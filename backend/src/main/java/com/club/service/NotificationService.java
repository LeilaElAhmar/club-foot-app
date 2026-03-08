package com.club.service;

import com.club.model.Notification;
import com.club.model.User;
import com.club.repository.NotificationRepository;
import com.club.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserRepository userRepository;

    public Notification createNotification(String message, User user) {
        Notification notification = Notification.builder()
                .message(message)
                .user(user)
                .isRead(false)
                .createdAt(LocalDateTime.now())
                .build();

        return notificationRepository.save(notification);
    }

    public List<Notification> getUnreadAdminNotifications() {
        return notificationRepository.findUnreadAdminNotifications();
    }

    public List<Notification> getAllAdminNotifications() {
        return notificationRepository.findAllAdminNotifications();
    }

    public Notification markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElse(null);
        if (notification != null) {
            notification.setIsRead(true);
            return notificationRepository.save(notification);
        }
        return null;
    }

    public void createRegistrationNotification(User user) {
        // Find all admin users to send notification to
        List<User> adminUsers = userRepository.findByRole(User.Role.ADMIN);

        for (User admin : adminUsers) {
            String message = "Nouvelle demande d'inscription : " + user.getEmail();
            createNotification(message, admin);
        }
    }
}