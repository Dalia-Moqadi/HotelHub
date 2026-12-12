package com.hotelhub.room;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Room {
    private final String roomNumber;
    private RoomStatus status;

    protected Room(String roomNumber, RoomStatus status) {
        this.roomNumber = Objects.requireNonNull(roomNumber, "roomNumber");
        this.status = Objects.requireNonNull(status, "status");
    }

    public final String getRoomNumber() { return roomNumber; }
    public final RoomStatus getStatus() { return status; }
    public final void setStatus(RoomStatus status) { this.status = Objects.requireNonNull(status); }
    public abstract String getType();
    public abstract BigDecimal chargeForStay(int nights);

    public final boolean isBookable() { return status == RoomStatus.AVAILABLE; }
}
