package org.route.lms.certificate.entity;

import org.route.lms.enrollment.entity.Enrollment;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Entity
@Table(name = "certificates")
@Getter
@Setter
@NoArgsConstructor
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "enrollment_id", nullable = false, unique = true)
    private Enrollment enrollment;

    @Column(nullable = false, unique = true, length = 8)
    private String verificationCode;

    @Column(nullable = false)
    private Double finalGrade;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Timestamp issuedAt;
}
