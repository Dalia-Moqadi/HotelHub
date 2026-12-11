package com.hotelhub.pricing;

import java.math.BigDecimal;

public final class RamadanOfferStrategy implements PricingStrategy {
    private static final BigDecimal OFFER = new BigDecimal("0.85");
    @Override public BigDecimal apply(BigDecimal subtotal, PricingContext context) {
        return subtotal.multiply(OFFER);
    }
}
