package com.learn.enumeration;

public enum VehicleType {
    CAR(5.0), MOTORCYCLE(3.0), BUS(10.0), TRUCK(15.0);

    private final double v;

    VehicleType(double v) {
        this.v = v;
    }

    public double getFloatValues() {
        return v;
    }
}