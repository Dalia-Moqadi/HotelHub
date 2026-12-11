package com.hotelhub.pricing;

import java.math.BigDecimal;

public final class AirportPickupDecorator extends PriceDecorator {
    private static final BigDecimal FEE = new BigDecimal("20.00");
    public AirportPickupDecorator(PriceCalculator wrapped) { super(wrapped); }
    @Override public BigDecimal calculate(int nights) { return wrapped.calculate(nights).add(FEE); }
}
