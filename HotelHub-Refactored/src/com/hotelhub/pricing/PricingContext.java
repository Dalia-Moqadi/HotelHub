package com.hotelhub.pricing;

import java.time.LocalDate;
import java.util.Objects;

public record PricingContext(LocalDate checkIn, int nights, MembershipLevel membership) {
    public PricingContext {
        Objects.requireNonNull(checkIn, "checkIn");
        Objects.requireNonNull(membership, "membership");
        if (nights <= 0) throw new IllegalArgumentException("Nights must be positive");
    }
}
