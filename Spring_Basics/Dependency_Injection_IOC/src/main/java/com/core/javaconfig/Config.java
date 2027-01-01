package com.core.javaconfig;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan(basePackages = "com.core.qualifier")
public class Config {

    //We can also Create Bean of any class Directly using Bean in this config  class it get the name of method by default if not specified
//    @Bean(name="teacher")
//    public Car getCar() {
//        return new Car();
//    }
}
