package com.electromove.charging.platform.u202418405.charging.domain.model.events;
 
 
import com.electromove.charging.platform.u202418405.shared.domain.model.valueobjects.Energy;
 
 
import java.time.LocalDateTime;
 
 
/**
 * Domain event published when a charging session has been created and has an id.
 *
 * @param stationId       station id
 * @param sessionId       generated session id
 * @param requestedEnergy requested energy
 * @param requestedAt     request date and time
 * @author Jean Pierre Condor Sandoval
 */
public record ChargingSessionCreatedEvent(Long stationId, Long sessionId,
                                          Energy requestedEnergy, LocalDateTime requestedAt) {
}
