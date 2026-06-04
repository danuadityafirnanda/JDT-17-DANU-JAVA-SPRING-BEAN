package com.indivaragroup.jdt17.spring.dasar.exam.configuration;

import com.indivaragroup.jdt17.spring.dasar.exam.DistributionService;
import com.indivaragroup.jdt17.spring.dasar.exam.model.Warehouse;
import com.indivaragroup.jdt17.spring.dasar.exam.service.CarSales;
import com.indivaragroup.jdt17.spring.dasar.exam.service.MotorcycleSales;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DistributionConfiguration {

    @Bean
    public DistributionService distributionService(
            Warehouse warehouse,
            @Qualifier("motor1") MotorcycleSales motorcycleSalesOne,
            @Qualifier("motor2") MotorcycleSales motorcycleSalesTwo,
            @Qualifier("motor3") MotorcycleSales motorcycleSalesThree,
            @Qualifier("mobil1") CarSales carSalesOne,
            @Qualifier("mobil2") CarSales carSalesTwo
            ) {
        return new DistributionService(
                warehouse,
                motorcycleSalesOne,
                motorcycleSalesThree,
                motorcycleSalesTwo,
                carSalesOne,
                carSalesTwo
        );
    }
}
