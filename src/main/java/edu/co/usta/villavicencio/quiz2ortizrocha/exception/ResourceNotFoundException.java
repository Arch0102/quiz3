package edu.co.usta.villavicencio.quiz2ortizrocha.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}