package com.hotelhub.report;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public record ReportBooking(LocalDate checkIn, LocalDate checkOut, String status,
                            BigDecimal total, BigDecimal refunded) {
    public ReportBooking {
        Objects.requireNonNull(checkIn); Objects.requireNonNull(checkOut);
        Objects.requireNonNull(status); Objects.requireNonNull(total); Objects.requireNonNull(refunded);
        if (!checkOut.isAfter(checkIn)) throw new IllegalArgumentException("Check-out must be after check-in");
    }
}
