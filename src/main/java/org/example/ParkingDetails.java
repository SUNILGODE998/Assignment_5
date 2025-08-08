package org.example;

import java.time.LocalDateTime;

public class ParkingDetails {
    private Vehicle vehicle;
    private String slot;
    private LocalDateTime entryTime;

    public ParkingDetails(Vehicle vehicle, String slot, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.slot = slot;
        this.entryTime = entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getSlot() {
        return slot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }
}
