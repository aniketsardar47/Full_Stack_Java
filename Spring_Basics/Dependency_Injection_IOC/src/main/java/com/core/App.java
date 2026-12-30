package com.core;

import com.core.concepts.Car;
import com.core.concepts.Engine;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println("Hello World!");
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        Engine engine = (Engine)context.getBean("engine1", Engine.class);
        engine.startEngine();
        System.out.println("------------------");
        Car car = context.getBean("car", Car.class);
        car.start();
    }
}
