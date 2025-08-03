package com.example.gupao.factory;

public class LandRoverFactory extends VehicleFactory {

    @Override
    protected IVehicleTest createVehicleTest() {
        super.init();
        return new LandRoverTest();
    }

    @Override
    protected IVehicleFuelConsumption createVehicleFuelConsumption() {
        super.init();
        return new LandRoverFuelConsumption();
    }


}
