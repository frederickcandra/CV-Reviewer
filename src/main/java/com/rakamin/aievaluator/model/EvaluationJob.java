package com.rakamin.aievaluator.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
public class EvaluationJob {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jobTitle;

    @ManyToOne
    private Document cv;

    @ManyToOne
    private Document projectReport;

    @Enumerated(EnumType.STRING)
    private JobStatus status;

    private Double cvMatchRate;
    private String cvFeedback;
    private Double projectScore;
    private String projectFeedback;
    private String overallSummary;

    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        status = JobStatus.QUEUED;
    }

    public enum JobStatus {
        QUEUED, PROCESSING, COMPLETED, FAILED
    }
}
