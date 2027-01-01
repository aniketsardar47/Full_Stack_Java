
# Dependency Injection (DI) & Inversion of Control (IoC) — Notes

Notes from practicing Spring XML configuration (`ClassPathXmlApplicationContext`, `config.xml`) and wiring dependencies in Java.

## Core Concepts

- **Inversion of Control (IoC):** A design principle where the framework/container manages object creation, lifecycle, and dependency wiring instead of classes creating their own dependencies using `new`.

- **Dependency Injection (DI):** A way to implement IoC by supplying a class's dependencies from the outside through constructor, setter, or field injection.

- **IoC Container (Spring):** Reads bean metadata (for example, `config.xml`), instantiates beans, resolves dependencies, and manages bean scopes (singleton by default).

## DI Styles in Spring

### 1. Constructor Injection

Dependencies are injected through the constructor of a class. Best suited for mandatory dependencies.

**Java:**

```java
public class Car {
    private final Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }
}
```

**XML Configuration:**

```xml
<bean id="engine" class="com.core.concepts.Engine"/>

<bean id="car" class="com.core.concepts.Car">
    <constructor-arg ref="engine"/>
</bean>
```

**Advantages:**

- Ensures mandatory dependencies are initialized.
- Supports immutability using the `final` keyword.
- Makes unit testing easier.
- Dependencies are explicitly declared.

### 2. Setter (Property) Injection

Dependencies are injected through setter methods after object creation. Useful for optional dependencies or mutable configuration.

**Java:**

```java
public class Car {
    private Engine engine;

    public Car() {}

    public void setEngine(Engine engine) {
        this.engine = engine;
    }
}
```

**XML Configuration:**

```xml
<bean id="engine" class="com.core.concepts.Engine"/>

<bean id="car" class="com.core.concepts.Car">
    <property name="engine" ref="engine"/>
</bean>
```

**Advantages:**

- Useful for optional dependencies.
- Allows dependencies to be changed after initialization.
- Provides flexibility in configuration.

### 3. Field Injection

Dependencies are directly injected into the fields of a class using the `@Autowired` annotation without requiring a constructor or setter method.

Spring uses reflection to inject dependencies into fields, including private fields.

**Java:**

```java
package com.core.concepts;

import org.springframework.beans.factory.annotation.Autowired;

public class Car {

    @Autowired
    private Engine engine;
}
```

**XML Configuration:**

```xml
<context:annotation-config/>

<bean id="engine" class="com.core.concepts.Engine"/>
<bean id="car" class="com.core.concepts.Car"/>
```

To enable annotation-based dependency injection, declare the `context` namespace in `config.xml`.

**Complete config.xml:**

```xml
<?xml version="1.0" encoding="UTF-8"?>

<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:context="http://www.springframework.org/schema/context"
       xsi:schemaLocation="
       http://www.springframework.org/schema/beans
       https://www.springframework.org/schema/beans/spring-beans.xsd
       http://www.springframework.org/schema/context
       https://www.springframework.org/schema/context/spring-context.xsd">

    <context:annotation-config/>

    <bean id="engine" class="com.core.concepts.Engine"/>
    <bean id="car" class="com.core.concepts.Car"/>

</beans>
```

**How Field Injection Works Internally:**

1. Spring reads the `config.xml` file.
2. The IoC container instantiates the beans.
3. `AutowiredAnnotationBeanPostProcessor` detects the `@Autowired` annotation.
4. Spring resolves the required dependency primarily by type.
5. Spring uses reflection to inject the dependency directly into the field.
6. The initialized bean becomes available for use.

**Advantages:**

- Reduces boilerplate code.
- Does not require constructors or setter methods.
- Simple and easy to implement.
- Supports injection into private fields.

**Disadvantages:**

- Makes unit testing more difficult.
- Dependencies are not explicitly visible through constructors.
- Does not support normal initialization of final dependency fields.
- Dependencies are unavailable during constructor execution.
- Can hide excessive dependencies.

> Field injection is annotation-driven, even when beans are configured using XML.

## Comparison of Dependency Injection Types

| Feature | Constructor Injection | Setter Injection | Field Injection |
|---|---|---|---|
| Injection mechanism | Constructor | Setter method | Reflection |
| Configuration | constructor-arg | property | @Autowired |
| Dependency type | Mandatory | Optional | Mandatory or optional |
| Immutability | Supported | Not supported | Not normally supported |
| Unit testing | Easy | Easy | More difficult |
| Dependency visibility | Explicit | Explicit | Less explicit |
| Boilerplate code | Moderate | High | Low |
| Injection timing | During construction | After construction | After construction |
| Production preference | High | Moderate | Low |

## Understanding the IoC Container

```java
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("configxml-temp.txt")) {

            Car car = context.getBean("car", Car.class);
        }
    }
}
```

The Spring IoC container is responsible for:

- Reading bean configuration metadata.
- Creating and initializing beans.
- Resolving and injecting dependencies.
- Managing bean scopes.
- Managing bean lifecycle.
- Destroying eligible beans when the container is closed.

## Relationship Between IoC and DI

```mermaid
flowchart TD
    A[Inversion of Control] --> B[Dependency Injection]
    B --> C[Constructor Injection]
    B --> D[Setter Injection]
    B --> E[Field Injection]
```

- IoC is a design principle.
- DI is a technique used to implement IoC.
- The Spring IoC container implements DI and manages application objects.

## Common Pitfalls & Fixes

- **BeanInstantiationException: No default constructor found:** Java removes the implicit no-argument constructor once a parameterized constructor is declared. Either configure `<constructor-arg>` in XML or provide an explicit no-argument constructor where appropriate.

- **Stale compiled classes:** After editing constructors or setters, rebuild the project (`target/classes`) before re-running `App`.

- **Circular dependencies:** A dependency cycle such as `A -> B -> A` can cause bean initialization failures. Prefer refactoring shared responsibilities or breaking dependency cycles.

- **NoSuchBeanDefinitionException:** Occurs when the required bean is not registered in the Spring IoC container.

- **NoUniqueBeanDefinitionException:** Occurs when multiple beans match a required dependency and Spring cannot determine which one to inject. Use `@Qualifier` or designate a primary bean.

- **Field injection not working:** Ensure `<context:annotation-config/>` is configured and the object is managed by the Spring IoC container.

- **NullPointerException with @Autowired:** Objects manually created using `new` do not automatically receive Spring-managed dependencies.

## Best Practices

- Prefer constructor injection for mandatory dependencies.
- Use setter injection for optional or reconfigurable dependencies.
- Avoid field injection in production applications when possible.
- Depend on interfaces rather than concrete implementations.
- Avoid circular dependencies.
- Keep classes loosely coupled and highly cohesive.
- Let the Spring IoC container manage dependencies.

## Quick Run Checklist

1. Confirm bean IDs and fully qualified class names in `config.xml`.
2. Match XML wiring (`<constructor-arg>` or `<property>`) to the Java class.
3. Enable `<context:annotation-config/>` when using `@Autowired`.
4. Ensure `config.xml` is available on the classpath.
5. Rebuild the project.
6. Run `App.main()` and verify dependency injection.

## Key Takeaways

- IoC transfers control of object creation and dependency management to the Spring container.
- DI reduces tight coupling between classes.
- Spring supports constructor, setter, and field injection.
- Constructor injection is generally recommended for production-level applications.
- Dependency injection improves maintainability, testability, and flexibility.
