package com.indivaragroup.jdt17.spring.dasar.configuration;

import com.indivaragroup.jdt17.spring.dasar.dependency.injection.HelloWorldInjection;
import com.indivaragroup.jdt17.spring.dasar.dependency.injection.dto.HelloInjection;
import com.indivaragroup.jdt17.spring.dasar.dependency.injection.dto.WorldInjection;
import com.indivaragroup.jdt17.spring.dasar.dto.HelloDTO;
import com.indivaragroup.jdt17.spring.dasar.dto.HelloWorld;
import com.indivaragroup.jdt17.spring.dasar.dto.WorldDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.DependsOn;

public class DependsOnConfiguration {
    @Bean
    @DependsOn (value = {"bar"})
    public HelloDTO foo(){
        System.out.println("ini foo");
        return new HelloDTO();
    }

    @Bean
    public WorldDTO bar(){
        System.out.println("ini bar");
        return new WorldDTO();
    }


}
