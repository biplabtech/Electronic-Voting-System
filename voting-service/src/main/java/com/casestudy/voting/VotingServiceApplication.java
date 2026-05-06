package com.casestudy.voting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = "com.casestudy")
@EnableFeignClients
public class VotingServiceApplication {

    public static void main(final String[] args) {
        SpringApplication.run(VotingServiceApplication.class, args);
    }
}
