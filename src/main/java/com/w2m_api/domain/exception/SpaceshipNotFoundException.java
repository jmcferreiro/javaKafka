package com.w2m_api.domain.exception;

public class SpaceshipNotFoundException extends RuntimeException{

    public SpaceshipNotFoundException(String message) {
        super(message);
    }

    public SpaceshipNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}
