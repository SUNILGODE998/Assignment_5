package org.example;

public class Electric extends Vehicle {
    public Electric(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
        this.vehicleType = "Electric";
    }

    @Override
    public double calculateFee(long hoursParked) {
        return hoursParked * 15;
    }
}