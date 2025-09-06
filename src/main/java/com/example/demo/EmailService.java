package com.example.demo;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class EmailService {

    @Async
    public CompletableFuture<String> sendEmail(String recipient) {
        try {
            Thread.sleep(5000); // simulate long task
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Email sent to: " + recipient);
        return CompletableFuture.completedFuture("Successfully sent the mail");
    }
}
