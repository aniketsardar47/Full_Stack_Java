package com.core.concepts;

public class Car {

    Engine engine;

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }


    public void start(){
        System.out.println("Engine Starting...");
        engine.startEngine();
        System.out.println("Car Started");
    }
}
