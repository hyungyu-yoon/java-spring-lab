package dev.learning.springcore.greeting;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GreetingServiceTest {

    private final GreetingService greetingService = new GreetingService();

    @Test
    void returnsDefaultMessageWhenNameIsBlank() {
        assertThat(greetingService.message(" ")).isEqualTo("Hello, Spring");
    }
}
