package com.example.gupao.factory;

public abstract class VehicleFactory {

    public void init(){
        System.out.printf("初始化数据");
    }

    protected abstract IVehicleTest createVehicleTest();

    protected abstract IVehicleFuelConsumption createVehicleFuelConsumption();


}
