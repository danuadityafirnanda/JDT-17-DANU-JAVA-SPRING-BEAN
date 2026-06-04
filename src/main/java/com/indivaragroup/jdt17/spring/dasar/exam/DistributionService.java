package com.indivaragroup.jdt17.spring.dasar.exam;

import com.indivaragroup.jdt17.spring.dasar.exam.model.Warehouse;
import com.indivaragroup.jdt17.spring.dasar.exam.service.CarSales;
import com.indivaragroup.jdt17.spring.dasar.exam.service.MotorcycleSales;
import com.indivaragroup.jdt17.spring.dasar.exam.service.Sales;

public class DistributionService {
    private Warehouse warehouse;
    private MotorcycleSales motorcycleSalesOne;
    private MotorcycleSales motorcycleSalesTwo;
    private MotorcycleSales motorcycleSalesThree;
    private CarSales carSalesOne;
    private CarSales carSalesTwo;


    public DistributionService(
            Warehouse warehouse,
            MotorcycleSales motorcycleSalesOne,
            MotorcycleSales motorcycleSalesTwo,
            MotorcycleSales motorcycleSalesThree,
            CarSales carSalesOne,
            CarSales carSalesTwo
    ){
        this.warehouse = warehouse;
        this.motorcycleSalesOne = motorcycleSalesOne;
        this.motorcycleSalesTwo = motorcycleSalesTwo;
        this.motorcycleSalesThree = motorcycleSalesThree;
        this.carSalesOne = carSalesOne;
        this.carSalesTwo = carSalesTwo;
    }

    public void distributeItem(){
        processToDistribute(motorcycleSalesOne, warehouse);
        processToDistribute(motorcycleSalesTwo, warehouse);
        processToDistribute(motorcycleSalesThree, warehouse);
        processToDistribute(carSalesOne, warehouse);
        processToDistribute(carSalesTwo, warehouse);

        System.out.printf("\n[SISA STOK] %s : %d unit\n", warehouse.getName(), warehouse.getStock());
    }

    private void processToDistribute (Sales sales, Warehouse warehouse){
        warehouse.reduceStock(50);

        System.out.printf("[DISTRIBUSI] Sales: %-4s | Wilayah: %8s | Kendaraan: %-5s | Gudang: %14s (stok: %d)%n",
                sales.getName(), sales.getRegion(), sales.getVehicleType(),
                warehouse.getName(), warehouse.getStock()
        );
    }
}
