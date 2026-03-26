package com.mayank.spring_boot_backend.service;

import com.mayank.spring_boot_backend.entity.Ticket;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    public void sendTicketConfirmationEmail(String toEmail, Ticket ticket) {
        // MOCK EMAIL SENDER
        logger.info("==================================================");
        logger.info("MOCK EMAIL SENDER:");
        logger.info("To: {}", toEmail);
        logger.info("Subject: Ticket Confirmation - Booking #{}", ticket.getId());
        logger.info("Body:");
        logger.info("Hello {},", ticket.getUser().getName());
        logger.info("Your ticket for {} has been successfully booked!", ticket.getRoute().getTrain().getName());
        logger.info("Route: {} to {}", ticket.getRoute().getSourceStation().getName(), ticket.getRoute().getDestinationStation().getName());
        logger.info("Seat: {}", ticket.getSeatNumber());
        logger.info("Total Price: ${}", ticket.getPrice());
        logger.info("Thank you for using our Train Navigation System.");
        logger.info("==================================================");
    }
}
