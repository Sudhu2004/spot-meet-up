package com.meetupoptimizer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MeetupOptimizerApplication {
    public static void main(String[] args) {
        SpringApplication.run(MeetupOptimizerApplication.class, args);
    }
}
