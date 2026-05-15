package com.agile.project.entity;

import com.agile.project.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StatusEnum status = StatusEnum.TO_DO;

    @Column
    private Integer estimatedHours;

    @Column
    private Integer actualHours;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @LastModifiedDate
    private LocalDateTime updatedDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_story_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private UserStory userStory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sprint_backlog_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private SprintBacklog sprintBacklog;

    public int getProgressPercentage() {
        if (estimatedHours != null && estimatedHours > 0 && actualHours != null) {
            return Math.min(100, (actualHours * 100) / estimatedHours);
        }
        return 0;
    }

    public boolean isOverdue() {
        return estimatedHours != null && actualHours != null && actualHours > estimatedHours;
    }
}