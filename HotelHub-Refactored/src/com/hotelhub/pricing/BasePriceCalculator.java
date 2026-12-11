package com.hotelhub.pricing;

import com.hotelhub.room.Room;
import java.util.Objects;

public final class BasePriceCalculator implements PriceCalculator {
    private final Room room;
    public BasePriceCalculator(Room room) { this.room = Objects.requireNonNull(room); }
    @Override public java.math.BigDecimal calculate(int nights) { return room.chargeForStay(nights); }
}
