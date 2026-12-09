
package com.shadrack.taskmanager.service;

import com.shadrack.taskmanager.config.TaskProperties;
import com.shadrack.taskmanager.dto.request.CreateTaskRequest;
import com.shadrack.taskmanager.dto.request.UpdateTaskRequest;
import com.shadrack.taskmanager.dto.response.TaskResponse;
import com.shadrack.taskmanager.entity.Task;
import com.shadrack.taskmanager.entity.TaskPriority;
import com.shadrack.taskmanager.entity.TaskStatus;
import com.shadrack.taskmanager.exception.TaskNotFoundException;
import com.shadrack.taskmanager.mapper.TaskMapper;
import com.shadrack.taskmanager.repository.TaskRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class TaskService {

    private static final Logger logger =
            LoggerFactory.getLogger(TaskService.class);

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final TaskProperties taskProperties;

    public TaskService(
            TaskRepository taskRepository,
            TaskMapper taskMapper,
            TaskProperties taskProperties
    ) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
        this.taskProperties = taskProperties;
    }

    // CREATE
    public TaskResponse createTask(CreateTaskRequest request) {

        logger.info("Creating task: {}", request.getTitle());

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        Task savedTask = taskRepository.save(task);

        logger.info("Task created successfully with ID: {}", savedTask.getId());

        return taskMapper.toResponse(savedTask);
    }

    // READ ALL
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasks() {

        logger.info("Retrieving all tasks");

        return taskRepository.findAll()
                .stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    // READ ONE
    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long id) {

        logger.info("Retrieving task with ID: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        return taskMapper.toResponse(task);
    }

    // SEARCH BY STATUS AND TITLE
    @Transactional(readOnly = true)
    public List<Task> getTasksByStatusAndTitle(TaskStatus status, String title) {

        logger.info("Searching tasks by status: {} and title: {}", status, title);

        return taskRepository.findByStatusAndTitle(status, title);
    }

    // UPDATE - PUT
    public TaskResponse updateTask(Long id, UpdateTaskRequest request) {

        logger.info("Updating task with ID: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        logger.info("Task updated successfully with ID: {}", id);

        return taskMapper.toResponse(task);
    }

    // UPDATE - PATCH
    public TaskResponse patchTask(Long id, Map<String, Object> updates) {

        logger.info("Partially updating task with ID: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        if (updates.containsKey("title")) {
            task.setTitle((String) updates.get("title"));
        }

        if (updates.containsKey("description")) {
            task.setDescription((String) updates.get("description"));
        }

        if (updates.containsKey("status")) {
            task.setStatus(TaskStatus.valueOf((String) updates.get("status")));
        }

        if (updates.containsKey("priority")) {
            task.setPriority(TaskPriority.valueOf((String) updates.get("priority")));
        }

        if (updates.containsKey("dueDate")) {
            Object dueDate = updates.get("dueDate");
            task.setDueDate(
                    dueDate == null ? null : LocalDate.parse((String) dueDate)
            );
        }

        logger.info("Task partially updated successfully with ID: {}", id);

        return taskMapper.toResponse(task);
    }

    // DELETE
    public void deleteTask(Long id) {

        logger.info("Deleting task with ID: {}", id);

        if (!taskProperties.isAllowTaskDeletion()) {
            logger.warn("Task deletion is disabled");
            throw new IllegalStateException(
                    "Task deletion is currently disabled."
            );
        }

        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }

        taskRepository.deleteById(id);

        logger.info("Task deleted successfully with ID: {}", id);
    }

    // PAGINATION AND SORTING
    @Transactional(readOnly = true)
    public Page<Task> getTasks(int page, int size) {

        logger.info("Retrieving tasks - page: {}, requested size: {}", page, size);

        int pageSize = size <= 0
                ? taskProperties.getDefaultPageSize()
                : Math.min(size, taskProperties.getMaximumPageSize());

        Pageable pageable = PageRequest.of(
                page,
                pageSize,
                Sort.by("title").ascending()
        );

        return taskRepository.findAll(pageable);
    }

    // FILTER BY STATUS
    @Transactional(readOnly = true)
    public List<Task> getTasksByStatus(TaskStatus status) {

        logger.info("Filtering tasks by status: {}", status);

        return taskRepository.findByStatus(status);
    }

    // FILTER BY PRIORITY
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByPriority(TaskPriority priority) {

        logger.info("Filtering tasks by priority: {}", priority);

        return taskRepository.findByPriority(priority)
                .stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    // SEARCH BY TITLE
    @Transactional(readOnly = true)
    public List<Task> searchByTitle(String title) {

        logger.info("Searching tasks by title: {}", title);

        return taskRepository.searchByTitle(title);
    }

    // SORT BY TITLE
    @Transactional(readOnly = true)
    public List<Task> getTasksSortedByTitle() {

        logger.info("Retrieving tasks sorted by title");

        return taskRepository.findAllSortedByTitle();
    }

    // AGGREGATE QUERIES
    @Transactional(readOnly = true)
    public long countTasks() {
        return taskRepository.countTasks();
    }

    @Transactional(readOnly = true)
    public long countTasksByStatus(TaskStatus status) {
        return taskRepository.countTasksByStatus(status);
    }

    // UPDATE STATUS
    public TaskResponse updateTaskStatus(Long id, TaskStatus status) {

        logger.info("Updating status of task ID: {} to {}", id, status);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        task.setStatus(status);

        return taskMapper.toResponse(task);
    }
}
