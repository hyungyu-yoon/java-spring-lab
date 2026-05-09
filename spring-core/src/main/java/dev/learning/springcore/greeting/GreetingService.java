package dev.learning.springcore.greeting;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String message(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, Spring";
        }

        return "Hello, " + name;
    }
}
