package com.electromove.charging.platform.u202418405.shared.domain.model.valueobjects;
 
 
import com.electromove.charging.platform.u202418405.shared.domain.exceptions.DomainValidationException;
 
 
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
 
 
/**
 * Immutable Value Object representing an amount of energy.
 * Non-negative, up to two decimals, representable in DECIMAL(15,2).
 *
 * @param amount energy amount
 * @param unit   energy unit
 * @author Jean Pierre Condor Sandoval
 */
public record Energy(BigDecimal amount, EnergyUnit unit) {
 
 
    private static final int MAX_SCALE = 2;
    private static final int MAX_INTEGER_DIGITS = 13;
 
 
    /**
     * Validates invariants and normalizes the amount to scale 2 without rounding.
     */
    public Energy {
        if (amount == null) throw new DomainValidationException("energy.amount.required");
        if (unit == null) throw new DomainValidationException("energy.unit.required");
        if (amount.signum() < 0) throw new DomainValidationException("energy.amount.negative");
        BigDecimal stripped = amount.stripTrailingZeros();
        if (stripped.scale() > MAX_SCALE) throw new DomainValidationException("energy.amount.scale");
        if (stripped.precision() - stripped.scale() > MAX_INTEGER_DIGITS) {
            throw new DomainValidationException("energy.amount.too-large");
        }
        amount = amount.setScale(MAX_SCALE, RoundingMode.UNNECESSARY);
    }
 
 
    /**
     * Subtracts another energy from this one.
     *
     * @param other energy to subtract (same unit)
     * @return a new Energy with the result
     */
    public Energy subtract(Energy other) {
        Objects.requireNonNull(other, "other");
        if (unit != other.unit) {
            throw new DomainValidationException("energy.unit.mismatch", unit, other.unit);
        }
        BigDecimal result = amount.subtract(other.amount);
        if (result.signum() < 0) throw new DomainValidationException("energy.subtract.negative");
        return new Energy(result, unit);
    }
 
 
    /**
     * Checks whether this energy is strictly greater than another one.
     *
     * @param other energy to compare
     * @return true if this amount is greater
     */
    public boolean isGreaterThan(Energy other) {
        return amount.compareTo(other.amount) > 0;
    }
 
 
    /** Equivalent when numeric amount and unit match, regardless of scale. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Energy that)) return false;
        return amount.compareTo(that.amount) == 0 && unit == that.unit;
    }
 
 
    /** Consistent with equals. */
    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
