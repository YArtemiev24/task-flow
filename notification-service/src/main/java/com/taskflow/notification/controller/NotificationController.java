package com.taskflow.notification.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    @PostMapping
    public String sendNotification(@RequestBody String message) {
        System.out.println("🔔 [NOTIFICATION] " + message);
        return "Notification sent successfully";
    }
}