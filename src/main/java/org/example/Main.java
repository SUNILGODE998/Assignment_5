package org.example;

public class Main {
    public static void main(String[] args) {
        try {
            ParkingManager parkingManager = new ParkingManager(10);  // 10 slots available

            Vehicle vehicle1 = new TwoWheeler("Aryan", "MH12AB0000", "999999999");
            Vehicle vehicle2 = new FourWheeler("Akshat", "MH14XY7462", "0000000001");

            System.out.println("Vehicle added: " + vehicle1.getVehicleNumber() + " | Slot: P1 | Entry Time: " + vehicle1.getEntryTime());
            parkingManager.parkVehicle(vehicle1);

            System.out.println("Vehicle added: " + vehicle2.getVehicleNumber() + " | Slot: P2 | Entry Time: " + vehicle2.getEntryTime());
            parkingManager.parkVehicle(vehicle2);

            System.out.println(parkingManager.unparkVehicle("MH14XY7462"));

            parkingManager.generateReport();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
