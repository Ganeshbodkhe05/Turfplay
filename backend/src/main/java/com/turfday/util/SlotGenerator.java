package com.turfday.util;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public final class SlotGenerator {
    private SlotGenerator() {}

    public static List<String> hourlySlots(LocalTime open, LocalTime close) {
        List<String> slots = new ArrayList<>();
        LocalTime cursor = open;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        while (cursor.isBefore(close)) {
            LocalTime end = cursor.plusHours(1);
            if (end.isAfter(close)) break;
            slots.add(cursor.format(formatter) + "-" + end.format(formatter));
            cursor = end;
        }
        return slots;
    }
}
