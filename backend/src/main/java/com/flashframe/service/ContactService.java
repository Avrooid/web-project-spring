package com.flashframe.service;

import com.flashframe.dto.contact.ContactRequest;
import com.flashframe.entity.ContactMessage;
import com.flashframe.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactMessageRepository contactMessageRepository;
    private final JavaMailSender mailSender;

    @Value("${app.mail.from}")
    private String fromAddress;

    @Value("${app.mail.to}")
    private String destinationAddress;

    public void sendMessage(ContactRequest request) {
        ContactMessage message = ContactMessage.builder()
                .name(request.name().trim())
                .email(request.email().trim().toLowerCase())
                .phone(request.phone().trim())
                .message(request.message().trim())
                .build();

        contactMessageRepository.save(message);

        SimpleMailMessage email = new SimpleMailMessage();
        email.setFrom(fromAddress);
        email.setTo(destinationAddress);
        email.setReplyTo(message.getEmail());
        email.setSubject("FlashFrame contact request from " + message.getName());
        email.setText("""
                New contact message from FlashFrame website.

                Name: %s
                Email: %s
                Phone: %s

                Message:
                %s
                """.formatted(
                message.getName(),
                message.getEmail(),
                message.getPhone(),
                message.getMessage()
        ));

        mailSender.send(email);
    }
}
