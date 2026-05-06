package com.casestudy.candidate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.casestudy")
public class CandidateServiceApplication {

    public static void main(final String[] args) {
        SpringApplication.run(CandidateServiceApplication.class, args);
    }
}
