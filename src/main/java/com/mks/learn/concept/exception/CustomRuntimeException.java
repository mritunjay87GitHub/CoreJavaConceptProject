package com.mks.learn.concept.exception;

/**
 * There are several differences between RuntimeException and other Exceptions in Java programming language:
 *
 * RuntimeException is a subclass of Exception, but other Exceptions are not subclasses of RuntimeException.
 *
 *  RuntimeException is not checked by the compiler, but other Exceptions are checked by the compiler.
 *
 * RuntimeException can be thrown by the Java virtual machine (JVM) or by the application, but other Exceptions can only be thrown by the application.
 *
 *  RuntimeException represents a failure that could not be reasonably anticipated by the application,
 * but other Exceptions represents a failure that could be reasonably anticipated by the application.
 */
public class CustomRuntimeException extends RuntimeException{
    public CustomRuntimeException() {
    }

    public CustomRuntimeException(String message) {
        super(message);
    }

    public CustomRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }

    public CustomRuntimeException(Throwable cause) {
        super(cause);
    }

    public CustomRuntimeException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
