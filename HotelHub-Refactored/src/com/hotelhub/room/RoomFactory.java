package com.hotelhub.room;

@FunctionalInterface
public interface RoomFactory {
    Room create(String roomNumber, RoomStatus status);
}
