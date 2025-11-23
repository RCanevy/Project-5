//  Spring Data repository for Task entities
package com.rcanevy.task_manager_api.repository;

import com.rcanevy.task_manager_api.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository gives us CRUD methods like findAll(), findById(), save(), deleteById(), etc.
public interface TaskRepository extends JpaRepository<Task, Long> {
    // You can add custom query methods later if needed.
}
