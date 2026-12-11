package com.hotelhub.report;

import java.math.BigDecimal;
import java.time.YearMonth;

public record MonthlyReport(YearMonth month, double occupancyRate, BigDecimal revenue,
                            long bookedRoomNights, long availableRoomNights) {}
