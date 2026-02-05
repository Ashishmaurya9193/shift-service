package com.gigshift.allocation.shift.assignment.dto;

import com.gigshift.allocation.shift.assignment.model.AssignmentStatus;

import java.time.Instant;

public class AssignmentResponse {

    private String assignmentId;
    private String shiftId;
    private String workerId;
    private String employerId;
    private AssignmentStatus status;
    private Instant assignedAt;

    public AssignmentResponse(String assignmentId, String shiftId, String workerId,
                              String employerId, AssignmentStatus status, Instant assignedAt) {
        this.assignmentId = assignmentId;
        this.shiftId = shiftId;
        this.workerId = workerId;
        this.employerId = employerId;
        this.status = status;
        this.assignedAt = assignedAt;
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
