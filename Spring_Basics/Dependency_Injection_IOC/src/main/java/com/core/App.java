package com.core;

//For XML BAsed Configuration
//import com.core.concepts.Car;
//import com.core.concepts.Engine;
import com.core.javaconfig.Car;
import com.core.javaconfig.Config;
import com.core.javaconfig.Engine;

import com.core.qualifier.Human;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //XML Based Configuration
//        System.out.println("Hello World!");
//        ApplicationContext context = new ClassPathXmlApplicationContext("configxml-temp.txt");
//        Engine engine = (Engine)context.getBean("engine1", Engine.class);
//        engine.startEngine();
//        System.out.println("------------------");
//        Car car = context.getBean("car", Car.class);
//        car.start();


        //Java Based Configuration

                System.out.println("Hello World!");
        ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
//        Engine engine = (Engine)context.getBean("engine1", Engine.class);
//        engine.startEngine();
//        System.out.println("------------------");
//        Car car = context.getBean("car", Car.class);
//        car.start();

//        Qualifier Example
        Human human = context.getBean("human", Human.class);
        human.getDrink();
    }
}
