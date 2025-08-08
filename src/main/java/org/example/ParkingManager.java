package org.example;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

public class ParkingManager {
    private ParkingSlot parkingSlot;
    private Set<String> vehicleNumbers;
    private Map<String, ParkingDetails> parkingHistory;

    public ParkingManager(int totalSlots) {
        parkingSlot = new ParkingSlot(totalSlots);
        vehicleNumbers = new HashSet<>();
        parkingHistory = new HashMap<>();
    }

    public String parkVehicle(Vehicle vehicle) throws Exception {
        if (!vehicleNumbers.add(vehicle.getVehicleNumber())) {
            throw new InvalidVehicleNumberException("Vehicle already parked.");
        }
        String slot = parkingSlot.assignSlot(vehicle);
        ParkingDetails details = new ParkingDetails(vehicle, slot, LocalDateTime.now());
        parkingHistory.put(vehicle.getVehicleNumber(), details);
        return slot;
    }

    public String unparkVehicle(String vehicleNumber) throws Exception {
        Vehicle vehicle = parkingSlot.getVehicleByNumber(vehicleNumber);
        if (vehicle == null) {
            throw new InvalidExitException("Vehicle not found.");
        }

        long hoursParked = Duration.between(parkingHistory.get(vehicleNumber).getEntryTime(), LocalDateTime.now()).toHours();
        double fee = vehicle.calculateFee(hoursParked);
        parkingSlot.releaseSlot(vehicleNumber);
        parkingHistory.remove(vehicleNumber);

        return String.format("Vehicle exited: %s | Duration: %d hours | Fee: ₹%.2f", vehicleNumber, hoursParked, fee);
    }

    public List<String> getAllParkedVehicles() {
        List<String> parkedVehicles = new ArrayList<>();
        for (Vehicle vehicle : parkingSlot.getAllParkedVehicles()) {
            parkedVehicles.add(vehicle.getVehicleNumber() + " (" + vehicle.getVehicleType() + ")");
        }
        return parkedVehicles;
    }

    public void generateReport() {
        long twoWheelersCount = parkingHistory.values().stream().filter(v -> v.getVehicle().getVehicleType().equals("TwoWheeler")).count();
        long electricCount = parkingHistory.values().stream().filter(v -> v.getVehicle().getVehicleType().equals("Electric")).count();
        long longParkedTwoWheelers = parkingHistory.values().stream()
                .filter(v -> v.getVehicle().getVehicleType().equals("TwoWheeler") &&
                        Duration.between(v.getEntryTime(), LocalDateTime.now()).toHours() > 3)
                .count();

        System.out.println("[Admin Report: ]");
        System.out.println("Total Vehicles Parked: " + parkingHistory.size());
        System.out.println("Electric Vehicles: " + electricCount);
        System.out.println("2-Wheelers > 3 hours: " + longParkedTwoWheelers);
    }
}
