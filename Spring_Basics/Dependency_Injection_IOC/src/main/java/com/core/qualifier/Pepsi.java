package com.core.qualifier;

import org.springframework.stereotype.Component;

@Component
//To make default dependency type we can also use @Primary
public class Pepsi implements ColdDrink {
    @Override
    public void drink() {
        System.out.println("Drinking Pepsi...");
    }
}
