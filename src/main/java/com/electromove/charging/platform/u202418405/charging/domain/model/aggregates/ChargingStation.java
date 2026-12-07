package com.electromove.charging.platform.u202418405.charging.domain.model.aggregates;
 
 
import com.electromove.charging.platform.u202418405.charging.domain.model.valueobjects.StationStatus;
import com.electromove.charging.platform.u202418405.shared.domain.exceptions.ConflictException;
import com.electromove.charging.platform.u202418405.shared.domain.exceptions.DomainValidationException;
import com.electromove.charging.platform.u202418405.shared.domain.exceptions.UnprocessableEntityException;
import com.electromove.charging.platform.u202418405.shared.domain.model.valueobjects.Energy;
import lombok.Getter;
 
 
import java.util.regex.Pattern;
 
 
/**
 * Aggregate root representing a charging station with a single connector.
 * The station status is computed, never persisted.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Getter
public class ChargingStation {
 
 
    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("^EM-\\d{6}$");
 
 
    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private Energy availableEnergy;
    private Long activeSessionId;
    /** Opaque concurrency token read from persistence; it is kept as originally read. */
    private final Long version;
 
 
    /**
     * Creates a new station with no active session.
     *
     * @param stationCode     code with format EM-XXXXXX (6 digits)
     * @param locationCode    location code
     * @param availableEnergy energy available for new reservations
     */
    public ChargingStation(String stationCode, String locationCode, Energy availableEnergy) {
        this(null, validateStationCode(stationCode), validateLocationCode(locationCode),
                validateAvailableEnergy(availableEnergy), null, null);
    }
 
 
    private ChargingStation(Long id, String stationCode, String locationCode,
                            Energy availableEnergy, Long activeSessionId, Long version) {
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableEnergy = availableEnergy;
        this.activeSessionId = activeSessionId;
        this.version = version;
    }
 
 
    /**
     * Rebuilds a station from persisted data.
     *
     * @param id              station id
     * @param stationCode     station code
     * @param locationCode    location code
     * @param availableEnergy available energy
     * @param activeSessionId active session id (nullable)
     * @param version         version read from persistence
     * @return the rebuilt aggregate
     */
    public static ChargingStation rehydrate(Long id, String stationCode, String locationCode,
                                            Energy availableEnergy, Long activeSessionId, Long version) {
        return new ChargingStation(id, stationCode, locationCode, availableEnergy, activeSessionId, version);
    }
 
 
    /**
     * Computes the station status.
     *
     * @return AVAILABLE if energy is greater than zero and there is no active session
     */
    public StationStatus getStationStatus() {
        boolean hasEnergy = availableEnergy.amount().signum() > 0;
        return hasEnergy && activeSessionId == null ? StationStatus.AVAILABLE : StationStatus.UNAVAILABLE;
    }
 
 
    /**
     * @return true only when the computed status is AVAILABLE
     */
    public boolean isEligibleForCharging() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }
 
 
    /**
     * Checks whether the given session was already assigned to this station.
     *
     * @param sessionId session id
     * @return true if it is the active session
     */
    public boolean isProcessing(Long sessionId) {
        return activeSessionId != null && activeSessionId.equals(sessionId);
    }
 
 
    /**
     * Validates that the station can reserve the requested energy.
     *
     * @param requestedEnergy energy to reserve
     * @throws ConflictException              (409) if the station is not eligible
     * @throws UnprocessableEntityException   (422) if the unit differs or energy is insufficient
     */
    public void validateReservation(Energy requestedEnergy) {
        if (!isEligibleForCharging()) {
            throw new ConflictException("station.not-available");
        }
        if (availableEnergy.unit() != requestedEnergy.unit()) {
            throw new UnprocessableEntityException("energy.unit.mismatch",
                    availableEnergy.unit(), requestedEnergy.unit());
        }
        if (requestedEnergy.isGreaterThan(availableEnergy)) {
            throw new UnprocessableEntityException("station.insufficient-energy",
                    requestedEnergy.amount().toPlainString(), availableEnergy.amount().toPlainString());
        }
    }
 
 
    /**
     * Reserves energy and occupies the connector with the given session.
     *
     * @param sessionId       session that occupies the connector
     * @param requestedEnergy energy to subtract
     */
    public void reserve(Long sessionId, Energy requestedEnergy) {
        validateReservation(requestedEnergy);
        this.availableEnergy = availableEnergy.subtract(requestedEnergy);
        this.activeSessionId = sessionId;
    }
 
 
    private static String validateStationCode(String code) {
        if (code == null || !STATION_CODE_PATTERN.matcher(code).matches()) {
            throw new DomainValidationException("station.code.invalid");
        }
        return code;
    }
 
 
    private static String validateLocationCode(String code) {
        if (code == null || code.isBlank()) {
            throw new DomainValidationException("station.location-code.required");
        }
        return code;
    }
 
 
    private static Energy validateAvailableEnergy(Energy energy) {
        if (energy == null) {
            throw new DomainValidationException("station.available-energy.required");
        }
        return energy;
    }
}
