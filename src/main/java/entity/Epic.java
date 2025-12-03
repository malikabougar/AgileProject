package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.util.List;

@Data
@Builder
@Entity
@Table(name="Epics")
public class Epic {
    @Id
    private Long id;
    private String title;
    private String description;

    @OneToMany
    private List<UserStory> userStories;
}
