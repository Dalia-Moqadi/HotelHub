package com.hotelhub.payment;

import java.math.BigDecimal;

public interface PaymentGateway {
    PaymentResult pay(BigDecimal amount, String reference);
    PaymentResult refund(BigDecimal amount, String transactionId);
}
