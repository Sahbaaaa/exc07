package de.tu_darmstadt.tableflow;

import java.time.LocalDateTime;
import java.util.List;

public class TableAssignment {
    public static class Restaurant {
        public String name;
    }

    public static class Table {
        public String tableNumber;
        public int seats;
        public boolean blocked;
        public Restaurant restaurant;
    }

    public static class ReservationRequest {
        public Restaurant restaurant;
        public LocalDateTime startTime;
        public int partySize;
    }

    public static Table findTable(List<Table> tables,
            ReservationRequest reservationRequest) {
        if (reservationRequest.partySize <= 0
                || reservationRequest.restaurant == null
                || reservationRequest.startTime == null) {
            throw new IllegalArgumentException();
        }
        for (Table table : tables) {
            boolean suitable = !table.blocked;
            if (table.seats < reservationRequest.partySize) {
                suitable = false;
            }
            if (table.restaurant != reservationRequest.restaurant) {
                suitable = false;
            }
            if (suitable) {
                return table;
            }
        }
        return null;
    }
}
