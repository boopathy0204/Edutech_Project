package edutech.project.controller;

import edutech.project.dto.response.NotificationResponseDTO;
import edutech.project.model.Notification;
import edutech.project.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notification")
public class NotificationController {
    @Autowired
    private NotificationService notificationService;
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<NotificationResponseDTO>> getNotifications(@PathVariable Long studentId) {
        return ResponseEntity.ok(notificationService.getNotifications(studentId));
    }
    @PutMapping("/{notificationId}/read")
    public ResponseEntity<String> markAsRead(@PathVariable Long notificationId) {
        notificationService.markAsRead(notificationId);
        return ResponseEntity.ok("Notification marked as read");
    }
    @GetMapping("/student/{studentId}/unread")
    public ResponseEntity<List<NotificationResponseDTO>> getUnreadNotifications(@PathVariable Long studentId) {
        return ResponseEntity.ok(notificationService.getUnreadNotifications(studentId));
    }
}