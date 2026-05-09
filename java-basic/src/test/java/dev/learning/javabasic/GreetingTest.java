package dev.learning.javabasic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingTest {

    private final Greeting greeting = new Greeting();

    @Test
    void returnsDefaultMessageWhenNameIsBlank() {
        assertEquals("Hello, Java", greeting.message(" "));
    }

    @Test
    void returnsPersonalizedMessage() {
        assertEquals("Hello, Spring", greeting.message("Spring"));
    }
}
