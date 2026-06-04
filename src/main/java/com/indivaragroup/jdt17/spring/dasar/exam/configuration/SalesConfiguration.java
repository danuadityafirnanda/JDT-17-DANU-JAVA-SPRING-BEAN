package com.indivaragroup.jdt17.spring.dasar.exam.configuration;

import com.indivaragroup.jdt17.spring.dasar.exam.service.CarSales;
import com.indivaragroup.jdt17.spring.dasar.exam.service.MotorcycleSales;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SalesConfiguration {

    @Bean("motor1")
    public MotorcycleSales motorcycleSalesOne(){
        return new MotorcycleSales("Andi", "Zona A");
    }

    @Bean("motor2")
    public MotorcycleSales motorcycleSalesTwo(){
        return new MotorcycleSales("Budi", "Zona B");
    }

    @Bean("motor3")
    public MotorcycleSales motorcycleSalesThree(){
        return new MotorcycleSales("Cici", "Zona C");
    }

    @Bean("mobil1")
    public CarSales carSalesOne(){
        return new CarSales("Dedi", "Zona D");
    }

    @Bean("mobil2")
    public CarSales carSalesTwo(){
        return new CarSales("Eka", "Zona E");
    }
}
