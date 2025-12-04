package com.xp.taches.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xp.taches.models.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    


}
