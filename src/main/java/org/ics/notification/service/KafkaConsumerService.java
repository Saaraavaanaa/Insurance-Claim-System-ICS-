package org.ics.notification.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService
{
    private final EmailService emailService;
    private final String notificationEmail;

    public KafkaConsumerService(
            EmailService emailService,
            @Value("${ics.notification.email}") String notificationEmail
    ) {
        this.emailService = emailService;
        this.notificationEmail = notificationEmail;
    }

    @KafkaListener(topics = "notification-topic", groupId = "notification-group")
    public void consumeNotification(String message) {

            emailService.sendEmail(
                    notificationEmail,
                    "Claim Status Update",
                    "Your claim has been "+ message
            );

    }
}
