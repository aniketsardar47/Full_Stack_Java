package com.core.javaconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("car")
public class Car {

    // Field Injection
    @Autowired
    private Engine engine;

    // Constructor Injection
    // @Autowired
    public Car(Engine engine) {
        this.engine = engine;
        System.out.println("Setting using constructor.....");
    }

    public Engine getEngine() {
        return engine;
    }

    // Setter Injection
    // @Autowired
    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Setting engine using setter.....");
    }

    public void start() {
        System.out.println("Engine Starting...");
        engine.startEngine();
        System.out.println("Car Started");
    }
}