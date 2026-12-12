package com.hotelhub.room;

public final class RoomFactories {
    private RoomFactories() {}
    public static RoomFactory single() { return SingleRoom::new; }
    public static RoomFactory doubleRoom() { return DoubleRoom::new; }
    public static RoomFactory suite() { return SuiteRoom::new; }
}
