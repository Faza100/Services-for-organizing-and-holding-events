package com.example.my_project.exeption;

public class KafkaException extends RuntimeException {

    public KafkaException(String message) {
        super(message);
    }
}
