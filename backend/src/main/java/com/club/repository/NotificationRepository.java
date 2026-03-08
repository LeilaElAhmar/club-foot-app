package com.club.repository;

import com.club.model.Notification;
import com.club.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserId(Long userId);

    @Query("SELECT n FROM Notification n WHERE n.user.role = 'ADMIN' AND n.isRead = false ORDER BY n.createdAt DESC")
    List<Notification> findUnreadAdminNotifications();

    @Query("SELECT n FROM Notification n WHERE n.user.role = 'ADMIN' ORDER BY n.createdAt DESC")
    List<Notification> findAllAdminNotifications();
}