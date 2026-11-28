package com.actionplatformplayground.web_java_quarkus.core;

public class NotFoundException extends DomainException {
    public NotFoundException(String message) {
        super(404, "not_found", message, null);
    }
}
