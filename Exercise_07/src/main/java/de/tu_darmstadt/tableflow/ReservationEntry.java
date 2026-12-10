package de.tu_darmstadt.tableflow;

import java.time.LocalDateTime;
import java.util.List;

public class ReservationEntry {
    private final String a;
    private final LocalDateTime b;
    private final int c;
    private final int d;
    private final List<String> e;

    public ReservationEntry(String x, LocalDateTime y, int z,
            int w, List<String> v) {
        if (x == null || x.isBlank() || y == null || v == null) {
            throw new IllegalArgumentException();
        }
        if (z <= 0 || w <= 0) {
            throw new IllegalArgumentException();
        }
        a = x;
        b = y;
        c = z;
        d = w;
        e = v;
    }

    public boolean check(ReservationEntry other) {
        if (other == null) {
            throw new IllegalArgumentException();
        }
        LocalDateTime endTime = b.plusMinutes(d);
        LocalDateTime otherEndTime = other.b.plusMinutes(other.d);
        return b.isBefore(otherEndTime) && other.b.isBefore(endTime);
    }

    public double getDurationHours() {
        double t = d / 60.0;
        return t;
    }

    public String getRestaurantName() {
        return a;
    }

    public int getPartySize() {
        return c;
    }

    @Override
    public String toString() {
        return a + " / " + b + " / " + c + " guests; "
                + d + " min; " + e.size() + " special requests";
    }
}
