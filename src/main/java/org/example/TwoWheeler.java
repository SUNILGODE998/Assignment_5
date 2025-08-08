package org.example;

public class TwoWheeler extends Vehicle {
    public TwoWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
        this.vehicleType = "TwoWheeler";
    }

    @Override
    public double calculateFee(long hoursParked) {
        return hoursParked * 10;  // ₹10 per hour for Two-Wheelers
    }
}

