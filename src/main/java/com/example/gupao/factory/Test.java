package com.example.gupao.factory;

public class Test {

    public static void main(String[] args) {
        VehicleFactory vehicleFactory = new LandRoverFactory();
        vehicleFactory.createVehicleTest().testVehicle();
        vehicleFactory.createVehicleFuelConsumption().testVehicleFuelConsumption();
    }
}
