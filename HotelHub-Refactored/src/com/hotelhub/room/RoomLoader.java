package com.hotelhub.room;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Loads TYPE;ROOM_NUMBER[;STATUS] records without hard-coding room types in the parser. */
public final class RoomLoader {
    private final Map<String, RoomFactory> factories;

    public RoomLoader(Map<String, RoomFactory> factories) {
        Map<String, RoomFactory> copy = new LinkedHashMap<>();
        factories.forEach((type, factory) -> copy.put(type.toUpperCase(Locale.ROOT), factory));
        this.factories = Collections.unmodifiableMap(copy);
    }

    public static RoomLoader defaultLoader() {
        Map<String, RoomFactory> map = new LinkedHashMap<>();
        map.put("SINGLE", RoomFactories.single());
        map.put("DOUBLE", RoomFactories.doubleRoom());
        map.put("SUITE", RoomFactories.suite());
        return new RoomLoader(map);
    }

    public List<Room> load(Path file) throws IOException {
        List<Room> rooms = new ArrayList<>();
        int lineNumber = 0;
        for (String raw : Files.readAllLines(file)) {
            lineNumber++;
            String line = raw.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            String[] fields = line.split(";");
            if (fields.length < 2 || fields.length > 3) {
                throw new IllegalArgumentException("Invalid rooms.txt line " + lineNumber + ": " + line);
            }
            String type = fields[0].trim().toUpperCase(Locale.ROOT);
            String number = fields[1].trim();
            RoomStatus status = fields.length == 3
                    ? RoomStatus.valueOf(fields[2].trim().toUpperCase(Locale.ROOT))
                    : RoomStatus.AVAILABLE;
            RoomFactory factory = factories.get(type);
            if (factory == null) throw new IllegalArgumentException("No RoomFactory registered for type: " + type);
            rooms.add(factory.create(number, status));
        }
        return Collections.unmodifiableList(rooms);
    }
}
