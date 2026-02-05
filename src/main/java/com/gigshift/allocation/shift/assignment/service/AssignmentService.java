package com.gigshift.allocation.shift.assignment.service;

import com.gigshift.allocation.shift.assignment.dto.AssignmentResponse;
import com.gigshift.allocation.shift.assignment.model.Assignment;
import com.gigshift.allocation.shift.assignment.model.AssignmentStatus;
import com.gigshift.allocation.shift.assignment.repository.AssignmentRepository;
import com.gigshift.allocation.shift.catalog.model.Shift;
import com.gigshift.allocation.shift.catalog.model.ShiftStatus;
import com.gigshift.allocation.shift.catalog.repository.ShiftRepository;
import com.gigshift.allocation.shift.selection.model.ShiftSelection;
import com.gigshift.allocation.shift.selection.repository.ShiftSelectionRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final ShiftRepository shiftRepository;
    private final ShiftSelectionRepository selectionRepository;

    public AssignmentService(AssignmentRepository assignmentRepository,
                             ShiftRepository shiftRepository,
                             ShiftSelectionRepository selectionRepository) {
        this.assignmentRepository = assignmentRepository;
        this.shiftRepository = shiftRepository;
        this.selectionRepository = selectionRepository;
    }

    @Transactional
    public AssignmentResponse confirmWorkerForShift(String employerId, String shiftId, String workerId) {
        Shift shift = shiftRepository.findById(shiftId)
                .orElseThrow(() -> new EntityNotFoundException("Shift not found"));

        if (!shift.getEmployerId().equals(employerId)) {
            throw new AccessDeniedException("Not owner of this shift");
        }
        if (shift.getStatus() != ShiftStatus.OPEN) {
            throw new IllegalStateException("Shift is not open for assignment");
        }

        ShiftSelection selection = selectionRepository
                .findByShiftIdAndWorkerId(shiftId, workerId)
                .orElseThrow(() -> new IllegalStateException("Worker did not apply for this shift"));

        Assignment assignment = new Assignment();
        assignment.setShiftId(shiftId);
        assignment.setWorkerId(workerId);
        assignment.setEmployerId(employerId);
        assignment.setStatus(AssignmentStatus.CONFIRMED);

        Assignment saved = assignmentRepository.save(assignment);

        shift.setStatus(ShiftStatus.ASSIGNED);
        shiftRepository.save(shift);

        return toResponse(saved);
    }

    public AssignmentResponse getAssignment(String assignmentId) {
        Assignment a = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new EntityNotFoundException("Assignment not found"));
        return toResponse(a);
    }

    private AssignmentResponse toResponse(Assignment a) {
        return new AssignmentResponse(
                a.getAssignmentId(),
                a.getShiftId(),
                a.getWorkerId(),
                a.getEmployerId(),
                a.getStatus(),
                a.getAssignedAt()
        );
    }
}
