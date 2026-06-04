package com.indivaragroup.jdt17.spring.dasar.configuration;

import com.indivaragroup.jdt17.spring.dasar.dto.HelloDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanNameConfiguration {

    @Bean(name = "helloSatuBean")
    public HelloDTO helloDto1(){
        return new HelloDTO();
    }

    @Bean(name = "helloDuaBean")
    public HelloDTO helloDto2(){
        return new HelloDTO();
    }
}

