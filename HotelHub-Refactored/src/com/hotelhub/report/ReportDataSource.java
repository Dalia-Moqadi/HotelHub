package com.hotelhub.report;

import java.util.List;

@FunctionalInterface
public interface ReportDataSource {
    List<ReportBooking> findAllBookings();
}
