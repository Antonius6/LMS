package org.route.lms.assignment.entity;

import org.route.lms.cohort.entity.Cohort;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Table(name = "assignments")
@Getter
@Setter
@NoArgsConstructor
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cohort_id", nullable = false)
    private Cohort cohort;

    @Column(nullable = false, length = 200)
    private String title;

    @Lob
    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private Integer maxScore;

    @Column(nullable = false)
    private Timestamp dueAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LatePolicy latePolicy;

    private Integer penaltyPercent;
}
