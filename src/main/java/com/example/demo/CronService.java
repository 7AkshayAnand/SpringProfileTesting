package com.example.demo;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class CronService {

    // Run every 5 seconds you can see on console
    @Scheduled(cron = "*/5 * * * * *")
    public void runEveryFiveSeconds() {
        System.out.println("Task executed at " + java.time.LocalTime.now());
    }
}
