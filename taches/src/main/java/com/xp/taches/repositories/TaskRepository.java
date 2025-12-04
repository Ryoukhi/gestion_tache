package com.xp.taches.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xp.taches.models.Task;
import com.xp.taches.utils.Statut;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatut(Statut statut);

}
