package com.shashank.journalApp.Services;

import com.shashank.journalApp.service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTest {

    @Autowired
    private EmailService emailService;

    @Test
    public void testingEmail(){
        emailService.mailSender("shashank.2226csit107@kiet.edu","Testing Java Mail Services","Hello good morning");
    }
}
