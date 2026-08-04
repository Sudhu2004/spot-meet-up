package com.meetupoptimizer.exception;

public class ParticipantNotFoundException extends RuntimeException {
    public ParticipantNotFoundException(String msg) {
        super(msg);
    }
}
