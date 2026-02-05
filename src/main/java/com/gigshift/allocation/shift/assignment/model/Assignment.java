package com.gigshift.allocation.shift.assignment.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "assignments")
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "assignment_id")
    private String assignmentId;

    @Setter
    @Column(name = "shift_id", nullable = false)
    private String shiftId;

    @Setter
    @Column(name = "worker_id", nullable = false)
    private String workerId;

    @Setter
    @Column(name = "employer_id", nullable = false)
    private String employerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssignmentStatus status = AssignmentStatus.CONFIRMED;

    @Column(name = "assigned_at", nullable = false, updatable = false)
    private Instant assignedAt;

    @PrePersist
    public void prePersist() {
        this.assignedAt = Instant.now();
    }

    public String getAssignmentId() {
        return assignmentId;
    }

    public String getShiftId() {
        return shiftId;
    }

    public String getWorkerId() {
        return workerId;
    }

    public String getEmployerId() {
        return employerId;
    }

    public AssignmentStatus getStatus() {
        return status;
    }

    public Instant getAssignedAt() {
        return assignedAt;
    }
}

