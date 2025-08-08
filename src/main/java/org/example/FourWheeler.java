package org.example;

public class FourWheeler extends Vehicle {
    public FourWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
        this.vehicleType = "FourWheeler";
    }

    @Override
    public double calculateFee(long hoursParked) {
        return hoursParked * 20;  // ₹20 per hour for Four-Wheelers
    }
}