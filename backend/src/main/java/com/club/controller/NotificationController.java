package com.club.controller;

import com.club.model.Notification;
import com.club.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('ADMIN')")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/notifications")
    public ResponseEntity<List<Notification>> getAdminNotifications() {
        List<Notification> notifications = notificationService.getAllAdminNotifications();
        return ResponseEntity.ok(notifications);
    }

    @PutMapping("/notifications/{id}/mark-as-read")
    public ResponseEntity<Notification> markNotificationAsRead(@PathVariable Long id) {
        Notification notification = notificationService.markAsRead(id);
        if (notification != null) {
            return ResponseEntity.ok(notification);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/notifications/unread")
    public ResponseEntity<List<Notification>> getUnreadAdminNotifications() {
        List<Notification> notifications = notificationService.getUnreadAdminNotifications();
        return ResponseEntity.ok(notifications);
    }
}