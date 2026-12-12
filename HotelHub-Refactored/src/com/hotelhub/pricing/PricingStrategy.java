package com.hotelhub.pricing;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal apply(BigDecimal subtotal, PricingContext context);
}
