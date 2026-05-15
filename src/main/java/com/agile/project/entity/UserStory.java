package com.agile.project.entity;

import com.agile.project.enums.MoSCoWEnum;
import com.agile.project.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user_stories")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class UserStory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(length = 2000)
    private String acceptanceCriteria;

    @Column(nullable = false)
    @Builder.Default
    private Integer priority = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StatusEnum status = StatusEnum.TO_DO;

    @Column
    private Integer storyPoints;

    // Facteurs de priorisation
    @Column
    @Builder.Default
    private Integer businessValue = 5;

    @Column
    @Builder.Default
    private Integer urgency = 5;

    @Column
    @Builder.Default
    private Integer complexity = 5;

    @Column
    @Builder.Default
    private Integer risk = 5;

    @Column
    @Builder.Default
    private Boolean hasDependencies = false;

    @Enumerated(EnumType.STRING)
    @Column
    private MoSCoWEnum moscowCategory;

    @Column
    private Double wsjfScore;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @LastModifiedDate
    private LocalDateTime updatedDate;

    @OneToMany(mappedBy = "userStory", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Task> tasks = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "epic_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Epic epic;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_backlog_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private ProductBacklog productBacklog;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sprint_backlog_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private SprintBacklog sprintBacklog;

    public void addTask(Task task) {
        tasks.add(task);
        task.setUserStory(this);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
        task.setUserStory(null);
    }

    @PrePersist
    @PreUpdate
    public void calculateWsjfScore() {
        if (businessValue != null && urgency != null && risk != null && complexity != null) {
            double numerator = businessValue + urgency - risk;
            double denominator = complexity + 1.0;
            this.wsjfScore = numerator / denominator;
        }
    }
}