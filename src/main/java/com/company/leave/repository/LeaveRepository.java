package com.company.leave.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.company.leave.entity.Leave;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

    List<Leave> findByUserId(Long userId);

    
    List<Leave> findByStatus(String status);
}
