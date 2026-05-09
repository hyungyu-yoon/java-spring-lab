package dev.learning.javabasic;

public class Greeting {

    public String message(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, Java";
        }

        return "Hello, " + name;
    }
}
