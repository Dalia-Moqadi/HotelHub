package com.hotelhub.pricing;

import java.math.BigDecimal;

public final class ExtraBedDecorator extends PriceDecorator {
    private static final BigDecimal RATE = new BigDecimal("15.00");
    public ExtraBedDecorator(PriceCalculator wrapped) { super(wrapped); }
    @Override public BigDecimal calculate(int nights) {
        if (nights <= 0) throw new IllegalArgumentException("Nights must be positive");
        return wrapped.calculate(nights).add(RATE.multiply(BigDecimal.valueOf(nights)));
    }
}
