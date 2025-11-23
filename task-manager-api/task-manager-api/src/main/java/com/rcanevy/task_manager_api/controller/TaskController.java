// REST controller exposing CRUD endpoints for Task resources
package com.rcanevy.task_manager_api.controller;

import com.rcanevy.task_manager_api.model.Task;
import com.rcanevy.task_manager_api.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// @RestController = @Controller + @ResponseBody -> returns JSON directly
@RestController
// All endpoints will be under /api/tasks (e.g. /api/tasks, /api/tasks/1)
@RequestMapping("/api/tasks")
// Allow Angular dev server (http://localhost:4200) to call this API
@CrossOrigin(origins = "http://localhost:4200")
public class TaskController {

    //inject the TaskRepository to talk to the database
    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // GET /api/tasks -> return all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // GET /api/tasks/{id} -> return one task or 404
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        Optional<Task> maybeTask = taskRepository.findById(id);

        return maybeTask
                .map(ResponseEntity::ok)                         // 200 OK with body
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404 if missing
    }

    // POST /api/tasks -> create a new task
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task newTask) {
        // simple validation: title must not be blank
        if (newTask.getTitle() == null || newTask.getTitle().trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        // new tasks start as not completed
        newTask.setCompleted(false);

        Task saved = taskRepository.save(newTask);
        // 201 Created with the saved entity
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/tasks/{id} -> update an existing task
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @RequestBody Task updatedTask
    ) {
        Optional<Task> maybeExisting = taskRepository.findById(id);
        if (maybeExisting.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Task existing = maybeExisting.get();
        existing.setTitle(updatedTask.getTitle());
        existing.setDescription(updatedTask.getDescription());
        existing.setCompleted(updatedTask.isCompleted());

        Task saved = taskRepository.save(existing);
        return ResponseEntity.ok(saved);
    }

    // PUT /api/tasks/{id}/complete -> convenience endpoint to mark task as completed
    @PutMapping("/{id}/complete")
    public ResponseEntity<Task> markTaskComplete(@PathVariable Long id) {
        Optional<Task> maybeExisting = taskRepository.findById(id);
        if (maybeExisting.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Task existing = maybeExisting.get();
        existing.setCompleted(true);

        Task saved = taskRepository.save(existing);
        return ResponseEntity.ok(saved);
    }

    // DELETE /api/tasks/{id} -> delete task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        if (!taskRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        taskRepository.deleteById(id);
        // 204 No Content = success with no body
        return ResponseEntity.noContent().build();
    }
}
