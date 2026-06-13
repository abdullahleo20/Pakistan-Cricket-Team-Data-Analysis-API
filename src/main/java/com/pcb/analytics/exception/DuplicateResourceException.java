package com.pcb.analytics.exception;

/**
 * Thrown when an operation would create a duplicate resource,
 * e.g. a player with a jersey number that is already taken,
 * or a duplicate performance record for the same player and match.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
