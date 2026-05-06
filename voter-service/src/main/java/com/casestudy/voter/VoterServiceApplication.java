package com.casestudy.voter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.casestudy")
public class VoterServiceApplication {

    public static void main(final String[] args) {
        SpringApplication.run(VoterServiceApplication.class, args);
    }
}
