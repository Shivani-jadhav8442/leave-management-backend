package com.company.leave.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // ✅ THIS METHOD WAS MISSING / MISMATCHED
    public void sendLeaveApprovedMail(String toEmail,
                                      String userName,
                                      String startDate,
                                      String endDate) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Leave Approved");
        message.setText(
                "Hello " + userName + ",\n\n" +
                "Your leave has been APPROVED.\n\n" +
                "Leave Details:\n" +
                "From: " + startDate + "\n" +
                "To: " + endDate + "\n\n" +
                "Regards,\n" +
                "Leave Management Team"
        );

        mailSender.send(message);
    }
}
