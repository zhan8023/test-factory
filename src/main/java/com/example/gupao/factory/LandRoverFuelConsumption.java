package com.example.gupao.factory;

public class LandRoverFuelConsumption implements IVehicleFuelConsumption {
    @Override
    public String testVehicleFuelConsumption() {
        System.out.printf("10L");
        return "10L";
    }
}
