package com.xp.taches.models;

import java.time.LocalDate;

import com.xp.taches.utils.Statut;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private LocalDate echeance;
    private Statut statut;
}

