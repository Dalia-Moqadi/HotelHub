package com.hotelhub.pricing;

import java.math.BigDecimal;
import java.time.Month;

public final class StandardPricingStrategy implements PricingStrategy {
    private static final BigDecimal SUMMER = new BigDecimal("1.20");
    private static final BigDecimal LONG_STAY = new BigDecimal("0.90");
    private static final BigDecimal SILVER = new BigDecimal("0.95");
    private static final BigDecimal GOLD = new BigDecimal("0.90");

    @Override public BigDecimal apply(BigDecimal subtotal, PricingContext context) {
        BigDecimal amount = subtotal;
        Month month = context.checkIn().getMonth();
        if (month == Month.JULY || month == Month.AUGUST) amount = amount.multiply(SUMMER);
        if (context.nights() >= 7) amount = amount.multiply(LONG_STAY);
        amount = switch (context.membership()) {
            case REGULAR -> amount;
            case SILVER -> amount.multiply(SILVER);
            case GOLD -> amount.multiply(GOLD);
        };
        return amount;
    }
}
