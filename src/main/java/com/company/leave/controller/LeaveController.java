package com.company.leave.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.company.leave.entity.Leave;
import com.company.leave.repository.LeaveRepository;
import com.company.leave.service.LeaveService;

@RestController
@RequestMapping("/api/leaves")
@CrossOrigin("*")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;


    @Autowired
    private LeaveRepository leaveRepository;

    @PostMapping("/apply")
    public Leave apply(@RequestBody Leave leave) {
        return leaveService.applyLeave(leave);
    }

    @GetMapping("/user/{id}")
    public List<Leave> getUserLeaves(@PathVariable Long id) {
        return leaveService.getUserLeaves(id);
    }

    
    @GetMapping("/pending")
    public List<Leave> getPendingLeaves() {
        return leaveRepository.findByStatus("PENDING");
    }

    @PutMapping("/approve/{id}")
    public Leave approve(@PathVariable Long id) {
        return leaveService.approveLeave(id);
    }

    @PutMapping("/reject/{id}")
    public Leave reject(@PathVariable Long id) {
        return leaveService.rejectLeave(id);
    }
}
