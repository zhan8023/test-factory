package com.example.gupao.factory;

public class MaseratiFuelConsumption implements IVehicleFuelConsumption {
    @Override
    public String testVehicleFuelConsumption() {
        System.out.printf("12L");
        return "12L";
    }
}
