package com.gigshift.allocation.shiftcatalog.repository;

import com.gigshift.allocation.shiftcatalog.model.Shift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShiftRepository extends JpaRepository<Shift, String> {
    // later you can add custom queries if needed
}
