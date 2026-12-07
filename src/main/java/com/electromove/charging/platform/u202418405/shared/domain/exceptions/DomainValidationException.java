package com.electromove.charging.platform.u202418405.shared.domain.exceptions;
 
 
/**
 * Thrown when invalid data violates a domain invariant (HTTP 400).
 *
 * @author Jean Pierre Condor Sandoval
 */
public class DomainValidationException extends DomainException {
 
 
    /**
     * Creates a validation exception.
     *
     * @param messageKey i18n key
     * @param args       message arguments
     */
    public DomainValidationException(String messageKey, Object... args) {
        super(messageKey, args);
    }
}
