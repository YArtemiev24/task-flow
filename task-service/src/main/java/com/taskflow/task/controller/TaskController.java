package com.taskflow.task.controller;
import com.taskflow.task.entity.Task;
import com.taskflow.task.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskRepository taskRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${USER_SERVICE_URL:http://localhost:8081}")
    private String userServiceUrl;

    @Value("${NOTIFICATION_SERVICE_URL:http://localhost:8083}")
    private String notificationServiceUrl;

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        // 1. Проверяем существование пользователя через HTTP
        try {
            restTemplate.getForObject(userServiceUrl + "/users/" + task.getUserId(), Object.class);
        } catch (Exception e) {
            throw new RuntimeException("User not found!");
        }

        Task savedTask = taskRepository.save(task);

        // 2. Отправляем уведомление
        try {
            restTemplate.postForObject(notificationServiceUrl + "/notify",
                    "Task created: " + savedTask.getTitle(), String.class);
        } catch (Exception e) {
            System.out.println("Notification failed, but task created.");
        }

        return savedTask;
    }

    @GetMapping("/{id}")
    public Task getTask(@PathVariable Long id) {
        return taskRepository.findById(id).orElseThrow();
    }
}