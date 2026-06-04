package com.indivaragroup.jdt17.spring.dasar.configuration;

import com.indivaragroup.jdt17.spring.dasar.dto.HelloDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DuplicateBeanConfiguration {

    @Bean
    public HelloDTO helloDto1(){
        return new HelloDTO();
    }

    @Bean
    public HelloDTO helloDto2(){
        return new HelloDTO();
    }


}
