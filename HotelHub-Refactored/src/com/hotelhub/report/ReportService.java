package com.hotelhub.report;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public final class ReportService {
    private static final Set<String> REVENUE_STATUSES = Set.of("CONFIRMED", "CHECKED_IN", "CHECKED_OUT");
    private final ReportDataSource dataSource;
    private final int totalRooms;

    public ReportService(ReportDataSource dataSource, int totalRooms) {
        this.dataSource = Objects.requireNonNull(dataSource);
        if (totalRooms <= 0) throw new IllegalArgumentException("totalRooms must be positive");
        this.totalRooms = totalRooms;
    }

    public MonthlyReport generate(YearMonth month) {
        Objects.requireNonNull(month);
        LocalDate monthStart = month.atDay(1);
        LocalDate nextMonth = month.plusMonths(1).atDay(1);
        long bookedNights = 0;
        BigDecimal revenue = BigDecimal.ZERO;
        List<ReportBooking> bookings = dataSource.findAllBookings();
        for (ReportBooking booking : bookings) {
            LocalDate start = booking.checkIn().isAfter(monthStart) ? booking.checkIn() : monthStart;
            LocalDate end = booking.checkOut().isBefore(nextMonth) ? booking.checkOut() : nextMonth;
            if (end.isAfter(start) && !booking.status().equals("CANCELLED") && !booking.status().equals("NO_SHOW")) {
                bookedNights += java.time.temporal.ChronoUnit.DAYS.between(start, end);
            }
            if (REVENUE_STATUSES.contains(booking.status())) {
                revenue = revenue.add(booking.total()).subtract(booking.refunded());
            }
        }
        long capacity = (long) totalRooms * month.lengthOfMonth();
        double occupancy = (double) bookedNights / capacity;
        return new MonthlyReport(month, occupancy, revenue.setScale(2, RoundingMode.HALF_UP), bookedNights, capacity);
    }

    public void print(MonthlyReport report) {
        System.out.printf("Monthly report: %s%nOccupancy: %.2f%%%nRevenue: %s%n",
                report.month(), report.occupancyRate() * 100, report.revenue());
    }

    public void export(MonthlyReport report, Path output) throws IOException {
        String content = String.format("Monthly report: %s%nOccupancy: %.2f%%%nBooked room-nights: %d%nCapacity room-nights: %d%nRevenue: %s%n",
                report.month(), report.occupancyRate() * 100, report.bookedRoomNights(),
                report.availableRoomNights(), report.revenue());
        Files.writeString(output, content);
    }
}
