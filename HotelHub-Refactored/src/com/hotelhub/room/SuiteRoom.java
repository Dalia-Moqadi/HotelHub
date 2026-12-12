package com.hotelhub.room;

import java.math.BigDecimal;

public final class SuiteRoom extends Room {
    private static final BigDecimal ROOM_RATE = new BigDecimal("150.00");
    private static final BigDecimal BUTLER_PER_NIGHT = new BigDecimal("30.00");
    private static final BigDecimal WELCOME_BASKET_ONCE = new BigDecimal("25.00");
    public SuiteRoom(String number, RoomStatus status) { super(number, status); }
    @Override public String getType() { return "SUITE"; }
    @Override public BigDecimal chargeForStay(int nights) {
        if (nights <= 0) throw new IllegalArgumentException("Nights must be positive");
        return ROOM_RATE.add(BUTLER_PER_NIGHT).multiply(BigDecimal.valueOf(nights)).add(WELCOME_BASKET_ONCE);
    }
}
