package com.hotelhub.pricing;

import java.util.Objects;

public abstract class PriceDecorator implements PriceCalculator {
    protected final PriceCalculator wrapped;
    protected PriceDecorator(PriceCalculator wrapped) { this.wrapped = Objects.requireNonNull(wrapped); }
}
