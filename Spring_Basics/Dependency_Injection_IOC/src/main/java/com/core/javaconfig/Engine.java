package com.core.javaconfig;

import org.springframework.stereotype.Component;

@Component("engine1")
public class Engine {
    public void startEngine(){
        System.out.println("Engine Started...");
    }
}
