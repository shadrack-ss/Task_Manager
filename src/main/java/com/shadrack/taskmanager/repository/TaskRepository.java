
package com.shadrack.taskmanager.repository;

import com.shadrack.taskmanager.entity.Task;
import com.shadrack.taskmanager.entity.TaskPriority;
import com.shadrack.taskmanager.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Derived query: filter by status
    List<Task> findByStatus(TaskStatus status);

    // JPQL: multiple conditions
    @Query("""
        SELECT t FROM Task t
        WHERE t.status = :status
        AND t.title = :title
    """)
    List<Task> findByStatusAndTitle(
            @Param("status") TaskStatus status,
            @Param("title") String title
    );

    // JPQL: partial title search
    @Query("""
        SELECT t FROM Task t
        WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :title, '%'))
    """)
    List<Task> searchByTitle(@Param("title") String title);

    // JPQL: sorting
    @Query("""
        SELECT t FROM Task t
        ORDER BY t.title ASC
    """)
    List<Task> findAllSortedByTitle();

    // Aggregate queries
    @Query("SELECT COUNT(t) FROM Task t")
    long countTasks();

    @Query("""
        SELECT COUNT(t) FROM Task t
        WHERE t.status = :status
    """)
    long countTasksByStatus(@Param("status") TaskStatus status);

    // Derived query: filter by priority
    List<Task> findByPriority(TaskPriority priority);
}
