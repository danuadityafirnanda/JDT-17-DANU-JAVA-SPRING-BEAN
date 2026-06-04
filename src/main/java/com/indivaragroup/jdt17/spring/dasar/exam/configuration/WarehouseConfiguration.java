package com.indivaragroup.jdt17.spring.dasar.exam.configuration;

import com.indivaragroup.jdt17.spring.dasar.exam.model.Warehouse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WarehouseConfiguration {

    private Warehouse warehouse;

    @Bean
    public Warehouse getInstance() {
        if (warehouse == null) {
            return new Warehouse("Gudang Utaman", 1000);
        }
        return warehouse;
    }
}
