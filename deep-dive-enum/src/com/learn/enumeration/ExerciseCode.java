package com.learn.enumeration;

public class ExerciseCode {
    public static double calculateToll(VehicleType type) {
        return type.getFloatValues();
    }

    public static void main(String[] args) {
        System.out.println("CAR -> " + calculateToll(VehicleType.CAR));
        System.out.println("MOTORCYCLE -> " + calculateToll(VehicleType.MOTORCYCLE));
        System.out.println("BUS -> " + calculateToll(VehicleType.BUS));
        System.out.println("TRUCK -> " + calculateToll(VehicleType.TRUCK));
    }
}
