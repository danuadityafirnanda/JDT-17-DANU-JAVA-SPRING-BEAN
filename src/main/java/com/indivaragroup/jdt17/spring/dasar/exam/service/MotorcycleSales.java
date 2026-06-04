package com.indivaragroup.jdt17.spring.dasar.exam.service;

public class MotorcycleSales implements Sales {
    private String name;
    private String region;
    private String vehicleType;

    public MotorcycleSales(String name, String region){
        this.name = name;
        this.region = region;
        this.vehicleType = "Motor";
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getRegion() {
        return this.region;
    }

    @Override
    public String getVehicleType() {
        return this.vehicleType;
    }
}
