
package com.shadrack.taskmanager.controller;

import com.shadrack.taskmanager.dto.request.CreateTaskRequest;
import com.shadrack.taskmanager.dto.request.UpdateTaskRequest;
import com.shadrack.taskmanager.dto.response.TaskResponse;
import com.shadrack.taskmanager.entity.Task;
import com.shadrack.taskmanager.entity.TaskPriority;
import com.shadrack.taskmanager.entity.TaskStatus;
import com.shadrack.taskmanager.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse createTask(
            @Valid @RequestBody CreateTaskRequest request) {
        return taskService.createTask(request);
    }

    // READ ALL
    @GetMapping
    public List<TaskResponse> getTasks() {
        return taskService.getTasks();
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    // UPDATE - PUT
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskRequest request) {
        return ResponseEntity.ok(taskService.updateTask(id, request));
    }

    // UPDATE - PATCH
    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponse> patchTask(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(taskService.patchTask(id, updates));
    }

    // CHANGE STATUS
    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        TaskStatus status = TaskStatus.valueOf(request.get("status"));

        return ResponseEntity.ok(
                taskService.updateTaskStatus(id, status)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    // PAGINATION
    @GetMapping("/page")
    public Page<Task> getTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return taskService.getTasks(page, size);
    }

    // FILTER BY STATUS
    @GetMapping("/status")
    public List<Task> getTasksByStatus(@RequestParam TaskStatus status) {
        return taskService.getTasksByStatus(status);
    }

    // SEARCH BY TITLE
    @GetMapping("/search")
    public List<Task> searchByTitle(@RequestParam String title) {
        return taskService.searchByTitle(title);
    }

    // SORTING
    @GetMapping("/sorted")
    public List<Task> getTasksSortedByTitle() {
        return taskService.getTasksSortedByTitle();
    }

    // COUNT
    @GetMapping("/count")
    public long countTasks() {
        return taskService.countTasks();
    }

    // COUNT BY STATUS
    @GetMapping("/count/status")
    public long countTasksByStatus(@RequestParam TaskStatus status) {
        return taskService.countTasksByStatus(status);
    }

    @GetMapping("/priority")
    public ResponseEntity<List<TaskResponse>> getTasksByPriority(
            @RequestParam TaskPriority priority) {
        return ResponseEntity.ok(
                taskService.getTasksByPriority(priority)
        );
    }

}
