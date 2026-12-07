package com.electromove.charging.platform.u202418405.shared.domain.exceptions;
 
 
/**
 * Thrown when a requested resource does not exist (HTTP 404).
 *
 * @author Jean Pierre Condor Sandoval
 */
public class ResourceNotFoundException extends DomainException {
 
 
    /**
     * Creates a not found exception.
     *
     * @param messageKey i18n key
     * @param args       message arguments
     */
    public ResourceNotFoundException(String messageKey, Object... args) {
        super(messageKey, args);
    }
}
