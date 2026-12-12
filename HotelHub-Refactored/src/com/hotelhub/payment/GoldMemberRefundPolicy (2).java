package com.hotelhub.payment;

import java.math.BigDecimal;

public interface RefundPolicy {
    BigDecimal calculateRefund(BigDecimal originalAmount, long daysUntilCheckIn);
}
