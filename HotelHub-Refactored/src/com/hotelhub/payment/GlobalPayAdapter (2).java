package com.hotelhub.payment;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/** Application service; the chosen gateway is injected and reused for refunds. */
public final class PaymentService {
    private final PaymentGateway gateway;
    private final Clock clock;

    public PaymentService(PaymentGateway gateway, Clock clock) {
        this.gateway = Objects.requireNonNull(gateway);
        this.clock = Objects.requireNonNull(clock);
    }

    public PaymentResult pay(BigDecimal amount, String bookingReference) {
        return gateway.pay(amount.setScale(2, RoundingMode.HALF_UP), bookingReference);
    }

    public PaymentResult refund(BigDecimal originalAmount, LocalDate checkIn,
                                boolean goldMember, String paymentTransactionId) {
        Objects.requireNonNull(checkIn, "checkIn");
        RefundPolicy policy = goldMember ? new GoldMemberRefundPolicy() : new StandardRefundPolicy();
        long days = ChronoUnit.DAYS.between(LocalDate.now(clock), checkIn);
        BigDecimal refundAmount = policy.calculateRefund(originalAmount, days);
        if (refundAmount.signum() == 0)
            return PaymentResult.success(paymentTransactionId, "No refund is due under the policy");
        return gateway.refund(refundAmount, paymentTransactionId);
    }
}
