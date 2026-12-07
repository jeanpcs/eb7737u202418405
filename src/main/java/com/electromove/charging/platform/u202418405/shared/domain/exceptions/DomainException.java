package com.electromove.charging.platform.u202418405.shared.domain.exceptions;
 
 
import lombok.Getter;
 
 
/**
 * Base class for domain exceptions. Carries an i18n message key and its arguments.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Getter
public abstract class DomainException extends RuntimeException {
 
 
    private final String messageKey;
    private final transient Object[] args;
 
 
    /**
     * Creates a domain exception.
     *
     * @param messageKey i18n key defined in messages.properties
     * @param args       arguments used to format the message
     */
    protected DomainException(String messageKey, Object... args) {
        super(messageKey);
        this.messageKey = messageKey;
        this.args = args;
    }
}
