package entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data//englobe les notation suivant @Getter @Setter @RequiredArgsConstructor @tostring
@Builder
@Entity
@Table(name="SprintBacklog")
public class SprintBacklog {
    @Id
    private Long id;
    private String name;

    @OneToMany
    private List<UserStory> userStories;
    @OneToMany
    private List<Task> tasks;
}