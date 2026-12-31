package com.testDemoWebshop.exceptions;

/**
 * Thrown when a UI action fails. The original error is kept as the cause.
 *
 * @author ChaitanyaTawade
 */
public class ElementActionException extends FrameworkException {

    private static final long serialVersionUID = 1L;

    public ElementActionException(String message) {
        super(message);
    }

    public ElementActionException(String message, Throwable cause) {
        super(message, cause);
    }
}