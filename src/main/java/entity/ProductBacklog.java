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
@Table(name="ProductBacklogs")
public class ProductBacklog {
    @Id
    private Long id;
    private String name;
    private String description;

    @OneToMany
    private List<Epic> epics;
    @OneToMany
    private List<UserStory> userStories;

}
