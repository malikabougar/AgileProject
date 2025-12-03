package entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Builder
@Entity
@Table(name="Tasks")
public class Task {
    @Id
    private Long id;
    private String title;
    private String description;
    private String status;

    @ManyToOne
    private UserStory userStory;
    @ManyToOne
    private SprintBacklog sprintBacklog;
}