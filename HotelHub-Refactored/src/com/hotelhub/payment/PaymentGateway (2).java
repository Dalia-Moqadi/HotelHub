package com.hotelhub.payment;

import com.thirdparty.PayFastClient;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/** Adapter for the cents-based PayFast SDK. SDK codes are translated to PaymentResult. */
public final class PayFastAdapter implements PaymentGateway {
    private final PayFastClient client;
    private final String merchantKey;
    private final String currencyIso;
    private final Map<String, Long> paidAmountsByReference = new ConcurrentHashMap<>();

    public PayFastAdapter(PayFastClient client, String merchantKey, String currencyIso) {
        this.client = Objects.requireNonNull(client);
        this.merchantKey = requireText(merchantKey, "merchantKey");
        this.currencyIso = requireText(currencyIso, "currencyIso");
    }

    @Override public PaymentResult pay(BigDecimal amount, String reference) {
        try {
            long cents = toCents(amount);
            int code = client.makeTxn(merchantKey, cents, currencyIso);
            if (code == 0) {
                paidAmountsByReference.put(requireText(reference, "reference"), cents);
                return PaymentResult.success("PF-" + reference, "Payment successful");
            }
            return PaymentResult.failure(mapCode(code));
        } catch (ArithmeticException | IllegalArgumentException ex) {
            return PaymentResult.failure("Invalid PayFast payment amount: " + ex.getMessage());
        }
    }

    @Override public PaymentResult refund(BigDecimal amount, String transactionId) {
        try {
            long cents = toCents(amount);
            int code = client.reverseTxn(merchantKey, cents);
            if (code == 0) return PaymentResult.success(transactionId, "Refund successful");
            return PaymentResult.failure(mapCode(code));
        } catch (ArithmeticException | IllegalArgumentException ex) {
            return PaymentResult.failure("Invalid PayFast refund amount: " + ex.getMessage());
        }
    }

    private static long toCents(BigDecimal amount) {
        Objects.requireNonNull(amount, "amount");
        if (amount.signum() <= 0) throw new IllegalArgumentException("Amount must be positive");
        return amount.setScale(2, RoundingMode.UNNECESSARY).movePointRight(2).longValueExact();
    }

    private static String mapCode(int code) {
        return switch (code) {
            case 402 -> "PayFast rejected an invalid amount";
            case 451 -> "PayFast transaction limit exceeded (maximum 5000.00)";
            default -> "PayFast returned error code " + code;
        };
    }

    private static String requireText(String value, String name) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(name + " is required");
        return value;
    }
}
