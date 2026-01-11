package com.devtron.rally.domain.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class TaskList {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String title;
    private String description;
    @OneToMany(mappedBy = "taskList", cascade ={CascadeType.REMOVE,CascadeType.PERSIST}, fetch = FetchType.LAZY)
    private List<Task> tasks;
    private LocalDateTime dateCreated;
    private LocalDateTime dateUpdated;
}
