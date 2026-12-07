package com.electromove.charging.platform.u202418405.shared.domain.exceptions;
 
 
/**
 * Thrown when a well-formed request violates a business rule (HTTP 422).
 *
 * @author Jean Pierre Condor Sandoval
 */
public class UnprocessableEntityException extends DomainException {
 
 
    /**
     * Creates an unprocessable entity exception.
     *
     * @param messageKey i18n key
     * @param args       message arguments
     */
    public UnprocessableEntityException(String messageKey, Object... args) {
        super(messageKey, args);
    }
}
