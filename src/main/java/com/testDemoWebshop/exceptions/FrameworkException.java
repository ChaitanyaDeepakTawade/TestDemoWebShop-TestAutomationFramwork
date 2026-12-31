package com.testDemoWebshop.exceptions;

/**
 * Thrown when the framework itself cannot continue: wrong config, missing test data,
 * browser not starting or page not opening. The original error is kept as the cause.
 *
 * @author ChaitanyaTawade
 * @createdDate 31 Dec 2026
 */
public class FrameworkException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public FrameworkException(String message) {
        super(message);
    }

    public FrameworkException(String message, Throwable cause) {
        super(message, cause);
    }
}
