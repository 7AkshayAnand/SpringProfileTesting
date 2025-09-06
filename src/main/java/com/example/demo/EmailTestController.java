package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
public class EmailTestController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/send")
    public String sendEmail() throws Exception {
        CompletableFuture<String> future = emailService.sendEmail("user@example.com");
        System.out.println("after executing asynchronously i am sending response");

        // Wait for async result (optional, blocks current thread)
        return future.get();
    }


    @GetMapping("/get")
    public String getmsg(){
        return "immdedialtely reponse sent";
    }

}
