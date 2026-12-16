package com.example.hello;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String message() {
        return "Event Ticket Booking System is running";
    }
}