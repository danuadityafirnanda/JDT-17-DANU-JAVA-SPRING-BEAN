package com.indivaragroup.jdt17.spring.dasar.configuration;

import com.indivaragroup.jdt17.spring.dasar.dto.TestDTO;
import com.indivaragroup.jdt17.spring.dasar.dto.WorldDTO;
import com.indivaragroup.jdt17.spring.dasar.dto.HelloDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class BeanConfiguration {

    @Primary
    @Bean
    public HelloDTO helloDto(){
        return new HelloDTO();
    }

    @Bean
    public WorldDTO worldDto(){
        return new WorldDTO();
    }

    @Bean
    public TestDTO testDto(){
        return new TestDTO();
    }
}
