package com.hotelhub.payment;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class GoldMemberRefundPolicy implements RefundPolicy {
    @Override public BigDecimal calculateRefund(BigDecimal originalAmount, long daysUntilCheckIn) {
        if (originalAmount == null || originalAmount.signum() < 0)
            throw new IllegalArgumentException("Original amount cannot be negative or null");
        return originalAmount.setScale(2, RoundingMode.HALF_UP);
    }
}
