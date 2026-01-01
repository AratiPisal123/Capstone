// File: src/main/java/com/bluewall/order/exception/BusinessException.java
package com.bluewall.order.exception;

public class BusinessException extends RuntimeException {

    // Constructor with message
    public BusinessException(String message) {
        super(message);
    }

    // Constructor with message and cause
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
