package com.example.phimnganchill.config.Exception;
import org.springframework.context.annotation.Configuration;


public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message)
    {
        super(message);
    }
}
