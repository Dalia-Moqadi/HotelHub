package com.hotelhub.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class PricingService {
    private static final BigDecimal VAT = new BigDecimal("1.16");
    private PricingStrategy strategy;

    public PricingService(PricingStrategy initialStrategy) {
        this.strategy = Objects.requireNonNull(initialStrategy);
    }
    public void setStrategy(PricingStrategy strategy) { this.strategy = Objects.requireNonNull(strategy); }
    public PricingStrategy getStrategy() { return strategy; }

    public BigDecimal total(BigDecimal subtotal, PricingContext context) {
        Objects.requireNonNull(subtotal, "subtotal");
        if (subtotal.signum() < 0) throw new IllegalArgumentException("Subtotal cannot be negative");
        return strategy.apply(subtotal, context).multiply(VAT).setScale(2, RoundingMode.HALF_UP);
    }
}
