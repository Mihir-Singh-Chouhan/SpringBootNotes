package com.Auth;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class AuthApplication implements CommandLineRunner {

    public AuthApplication(ApplicationContext context) {
        this.context = context;
    }

    public static void main(String[] args) {
		SpringApplication.run(AuthApplication.class, args);
	}

    private final ApplicationContext context;


    @Override
    public void run(String... args) throws Exception {

        Payment stripePay = context.getBean("rayzorPay", Payment.class); // use camelcase name of service
        stripePay.payment();
    }
}
    