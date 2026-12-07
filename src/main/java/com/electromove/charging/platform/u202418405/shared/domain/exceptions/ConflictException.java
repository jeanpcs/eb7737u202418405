package com.electromove.charging.platform.u202418405.shared.domain.exceptions;
 
 
/**
 * Thrown when the resource state does not allow the operation (HTTP 409).
 *
 * @author Jean Pierre Condor Sandoval
 */
public class ConflictException extends DomainException {
 
 
    /**
     * Creates a conflict exception.
     *
     * @param messageKey i18n key
     * @param args       message arguments
     */
    public ConflictException(String messageKey, Object... args) {
        super(messageKey, args);
    }
}
