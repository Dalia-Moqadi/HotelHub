package com.hotelhub.payment;

import com.thirdparty.GlobalPayGateway;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Adapter for the BigDecimal/exception-based GlobalPay SDK. */
public final class GlobalPayAdapter implements PaymentGateway {
    private final GlobalPayGateway gateway;
    private final String apiToken;
    private final String currency;

    public GlobalPayAdapter(GlobalPayGateway gateway, String apiToken, String currency) {
        this.gateway = Objects.requireNonNull(gateway);
        this.apiToken = requireText(apiToken, "apiToken");
        this.currency = requireText(currency, "currency");
    }

    @Override public PaymentResult pay(BigDecimal amount, String reference) {
        try {
            BigDecimal safeAmount = normalize(amount);
            String id = gateway.charge(apiToken, safeAmount, currency, requireText(reference, "reference"));
            return PaymentResult.success(id, "Payment successful");
        } catch (GlobalPayGateway.GlobalPayException ex) {
            return PaymentResult.failure("GlobalPay declined payment: " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            return PaymentResult.failure("Invalid GlobalPay payment amount: " + ex.getMessage());
        }
    }

    @Override public PaymentResult refund(BigDecimal amount, String transactionId) {
        try {
            BigDecimal safeAmount = normalize(amount);
            gateway.refund(apiToken, requireText(transactionId, "transactionId"), safeAmount);
            return PaymentResult.success(transactionId, "Refund successful");
        } catch (GlobalPayGateway.GlobalPayException ex) {
            return PaymentResult.failure("GlobalPay rejected refund: " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            return PaymentResult.failure("Invalid GlobalPay refund amount: " + ex.getMessage());
        }
    }

    private static BigDecimal normalize(BigDecimal amount) {
        Objects.requireNonNull(amount, "amount");
        BigDecimal result = amount.setScale(2, RoundingMode.HALF_UP);
        if (result.signum() <= 0) throw new IllegalArgumentException("Amount must be positive");
        return result;
    }

    private static String requireText(String value, String name) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(name + " is required");
        return value;
    }
}
