package com.electromove.charging.platform.u202418405.charging.domain.model.valueobjects;
 
 
/**
 * Status of a charging session. Rejected requests are never persisted.
 *
 * @author Jean Pierre Condor Sandoval
 */
public enum SessionStatus {
    PENDING,
    COMPLETED,
    CANCELLED,
    REJECTED
}
