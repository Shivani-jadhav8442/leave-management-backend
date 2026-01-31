package com.company.leave.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.leave.entity.Leave;
import com.company.leave.repository.LeaveRepository;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private EmailService emailService;

    // ================= APPLY LEAVE =================
    public Leave applyLeave(Leave leave) {
        leave.setStatus("PENDING");
        return leaveRepository.save(leave);
    }

    // ================= USER LEAVES =================
    public List<Leave> getUserLeaves(Long userId) {
        return leaveRepository.findByUserId(userId);
    }

    // ================= ADMIN PENDING =================
    public List<Leave> getPendingLeaves() {
        return leaveRepository.findByStatus("PENDING");
    }

    // ================= APPROVE LEAVE =================
    public Leave approveLeave(Long id) {

        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        // 1️⃣ Update status
        leave.setStatus("APPROVED");

        Leave savedLeave = leaveRepository.save(leave);

        // 2️⃣ Send email (FAIL SAFE)
        try {
            emailService.sendLeaveApprovedMail(
                    savedLeave.getUser().getEmail(),
                    savedLeave.getUser().getName(),
                    savedLeave.getStartDate(),
                    savedLeave.getEndDate()
            );
        } catch (Exception e) {
            // 🔥 Email fail झालं तरी approve SUCCESSFUL
            System.out.println("Email sending failed: " + e.getMessage());
        }

        return savedLeave;
    }

    // ================= REJECT LEAVE =================
    public Leave rejectLeave(Long id) {

        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus("REJECTED");

        return leaveRepository.save(leave);
    }
}
