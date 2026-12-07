package com.electromove.charging.platform.u202418405.charging.domain.model.aggregates;
 
 
import com.electromove.charging.platform.u202418405.charging.domain.model.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202418405.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202418405.shared.domain.exceptions.DomainValidationException;
import com.electromove.charging.platform.u202418405.shared.domain.model.valueobjects.Energy;
import lombok.Getter;
 
 
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;
 
 
/**
 * Aggregate root representing a charging session request. Initial status is PENDING.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Getter
public class ChargingSession {
 
 
    private static final Pattern PLATE_PATTERN = Pattern.compile("^[A-Z]{3}[0-9]{3}$");
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");
 
 
    private final Long id;
    private final Long stationId;
    private final String vehiclePlate;
    private final Energy requestedEnergy;
    private final SessionStatus sessionStatus;
    private final LocalDateTime requestedAt;
 
 
    /**
     * Creates a new PENDING session validating all invariants (HTTP 400 on failure).
     *
     * @param command creation command
     */
    public ChargingSession(CreateChargingSessionCommand command) {
        this(null,
                validateStationId(command.stationId()),
                validatePlate(command.vehiclePlate()),
                validateEnergy(command.requestedEnergy()),
                SessionStatus.PENDING,
                validateRequestedAt(command.requestedAt()));
    }
 
 
    private ChargingSession(Long id, Long stationId, String vehiclePlate, Energy requestedEnergy,
                            SessionStatus sessionStatus, LocalDateTime requestedAt) {
        this.id = id;
        this.stationId = stationId;
        this.vehiclePlate = vehiclePlate;
        this.requestedEnergy = requestedEnergy;
        this.sessionStatus = sessionStatus;
        this.requestedAt = requestedAt;
    }
 
 
    /**
     * Rebuilds a session from persisted data.
     *
     * @param id              session id
     * @param stationId       station id
     * @param vehiclePlate    vehicle plate
     * @param requestedEnergy requested energy
     * @param sessionStatus   session status
     * @param requestedAt     request date and time
     * @return the rebuilt aggregate
     */
    public static ChargingSession rehydrate(Long id, Long stationId, String vehiclePlate,
                                            Energy requestedEnergy, SessionStatus sessionStatus,
                                            LocalDateTime requestedAt) {
        return new ChargingSession(id, stationId, vehiclePlate, requestedEnergy, sessionStatus, requestedAt);
    }
 
 
    private static Long validateStationId(Long stationId) {
        if (stationId == null || stationId <= 0) {
            throw new DomainValidationException("session.station-id.invalid");
        }
        return stationId;
    }
 
 
    private static String validatePlate(String plate) {
        if (plate == null || !PLATE_PATTERN.matcher(plate).matches()) {
            throw new DomainValidationException("session.vehicle-plate.invalid");
        }
        return plate;
    }
 
 
    private static Energy validateEnergy(Energy energy) {
        if (energy == null) {
            throw new DomainValidationException("session.requested-energy.required");
        }
        if (energy.amount().signum() <= 0) {
            throw new DomainValidationException("session.requested-energy.not-positive");
        }
        return energy;
    }
 
 
    private static LocalDateTime validateRequestedAt(LocalDateTime requestedAt) {
        if (requestedAt == null) {
            throw new DomainValidationException("session.requested-at.required");
        }
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new DomainValidationException("session.requested-at.future");
        }
        return requestedAt;
    }
}
