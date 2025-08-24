package com.example.UserApplication.Services;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@Component
public class CircuitBreakerService {
    public int someMethod() {
        int num;
        if (Math.random() > 0.5) {
            num = 0;
            throw new RuntimeException("Service failed");

        }
        else {
            num = 1;
        }
        return num;
    }

    // Fallback method in case of failure
    /*public String fallbackMethod(Exception exception) {
        return "Fallback response due to error: " + exception.getMessage();
    }*/



}
