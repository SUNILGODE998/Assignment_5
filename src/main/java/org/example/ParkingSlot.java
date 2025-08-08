package org.example;

import java.util.*;

public class ParkingSlot {
    private Queue<String> slots;
    private Map<String, Vehicle> vehicleMap;

    public ParkingSlot(int totalSlots) {
        slots = new LinkedList<>();
        vehicleMap = new HashMap<>();
        for (int i = 1; i <= totalSlots; i++) {
            slots.add("P" + i);
        }
    }

    public String assignSlot(Vehicle vehicle) throws Exception {
        if (slots.isEmpty()) {
            throw new FullParkingLotException("Parking lot is full.");
        }
        String slot = slots.poll();
        vehicleMap.put(vehicle.getVehicleNumber(), vehicle);
        return slot;
    }

    public void releaseSlot(String vehicleNumber) throws Exception {
        if (!vehicleMap.containsKey(vehicleNumber)) {
            throw new InvalidExitException("Vehicle not found in parking lot.");
        }
        vehicleMap.remove(vehicleNumber);
    }

    public Vehicle getVehicleByNumber(String vehicleNumber) {
        return vehicleMap.get(vehicleNumber);
    }

    public Collection<Vehicle> getAllParkedVehicles() {
        return vehicleMap.values();
    }
}
