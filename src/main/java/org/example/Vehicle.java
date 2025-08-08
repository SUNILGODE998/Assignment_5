package org.example;
import java.time.LocalDateTime;

public abstract class Vehicle {
    protected String ownerName;
    protected String vehicleNumber;
    protected String mobileNumber;
    protected LocalDateTime entryTime;
    protected String vehicleType;

    public Vehicle(String ownerName, String vehicleNumber, String mobileNumber) {
        this.ownerName = ownerName;
        this.vehicleNumber = vehicleNumber;
        this.mobileNumber = mobileNumber;
        this.entryTime = LocalDateTime.now();
    }

    public abstract double calculateFee(long hoursParked);

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }
}
