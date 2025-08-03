package com.example.gupao.factory;

public class MaseratiFactory extends VehicleFactory {


    @Override
    protected IVehicleTest createVehicleTest() {
        super.init();
        return new MaseratiTest();
    }

    @Override
    protected IVehicleFuelConsumption createVehicleFuelConsumption() {
        super.init();
        return new MaseratiFuelConsumption();
    }
}
