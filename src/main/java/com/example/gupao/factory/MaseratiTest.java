package com.example.gupao.factory;

public class MaseratiTest implements IVehicleTest{
    @Override
    public String testVehicle() {
        System.out.printf("非常完美");
        return "非常完美";
    }
}
