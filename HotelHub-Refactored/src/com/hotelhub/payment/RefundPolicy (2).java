package com.hotelhub.payment;

public record PaymentResult(boolean successful, String transactionId, String message) {
    public static PaymentResult success(String id, String message) {
        return new PaymentResult(true, id, message);
    }
    public static PaymentResult failure(String message) {
        return new PaymentResult(false, null, message);
    }
}
