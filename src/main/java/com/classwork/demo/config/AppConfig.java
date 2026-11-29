package com.classwork.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration // Tells Spring: "this class defines beans"
public class AppConfig {
    // Spring calls this method ONCE at startup and stores the result as a bean.
    // Any controller/service can now ask for a Clock and Spring will inject this one.
    @Bean
    public Clock systemClock() {
        return Clock.systemDefaultZone();
    }

    @Bean
    public String appGreeting() {
        return "Welcome to United International University Student Portal!";
    }
}