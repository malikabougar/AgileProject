package entity;

import jakarta.persistence.*;
import lombok.*;


import java.util.List;

@Data
@Builder
@Entity
@Table(name="UserStories")
public class UserStory {
    @Id
    private Long id;
    private String title;
    private String userRole;
    private String goal;
    private String benefit;
    private String priority;
    private String status;

    @ManyToOne// To Do, In Progress, Done
    private Epic epic;
    @ManyToOne
    private ProductBacklog productBacklog;
    @ManyToOne
    private SprintBacklog sprintBacklog;
    @OneToMany
    private List<Task> tasks;
}