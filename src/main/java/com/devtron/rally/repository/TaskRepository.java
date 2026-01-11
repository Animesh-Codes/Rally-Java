package com.devtron.rally.repository;

import com.devtron.rally.domain.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByTaskListId(UUID taskListId); //get the tasks associated with a particular task list using the foreign key

    Optional<Task> findByIdAndTaskListId(UUID taskId, UUID taskListId); //get a particular task associated with a particular task list using the foreign key
}
