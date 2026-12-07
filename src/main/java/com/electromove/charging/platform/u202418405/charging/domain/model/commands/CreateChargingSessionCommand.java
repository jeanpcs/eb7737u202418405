package com.electromove.charging.platform.u202418405.charging.domain.model.commands;
 
 
import com.electromove.charging.platform.u202418405.shared.domain.model.valueobjects.Energy;
 
 
import java.time.LocalDateTime;
 
 
/**
 * Command to register a charging session.
 *
 * @param stationId       target station id
 * @param vehiclePlate    vehicle plate (3 uppercase letters and 3 digits)
 * @param requestedEnergy energy requested
 * @param requestedAt     request date and time
 * @author Jean Pierre Condor Sandoval
 */
public record CreateChargingSessionCommand(Long stationId, String vehiclePlate,
                                           Energy requestedEnergy, LocalDateTime requestedAt) {
}
