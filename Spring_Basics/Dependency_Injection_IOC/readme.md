# Dependency Injection (DI) & Inversion of Control (IoC) — Notes

Notes from practicing Spring XML configuration (`ClassPathXmlApplicationContext`, `config.xml`) and wiring dependencies in Java.

## Core Concepts

* **Inversion of Control (IoC):** A design principle where the framework/container owns object creation, lifecycle, and wiring instead of classes calling `new` directly.
* **Dependency Injection (DI):** A way to implement IoC by supplying a class's dependencies from the outside (via constructor, setter/property, or field injection).
* **IoC Container (Spring):** Reads bean metadata (for example, `config.xml`), instantiates beans, resolves references, and manages scopes (singleton by default).

## DI Styles in Spring XML

### 1. Constructor Injection

Best when a dependency is mandatory.

```java
public class Car {
    private final Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }
}

```

```xml
<bean id="engine" class="com.core.concepts.Engine"/>
<bean id="car" class="com.core.concepts.Car">
    <constructor-arg ref="engine"/>
</bean>

```

### 2. Setter (Property) Injection

Useful for optional dependencies or mutable configuration.

```java
public class Car {
    private Engine engine;

    public Car() {}

    public void setEngine(Engine engine) {
        this.engine = engine;
    }
}

```

```xml
<bean id="engine" class="com.core.concepts.Engine"/>
<bean id="car" class="com.core.concepts.Car">
    <property name="engine" ref="engine"/>
</bean>

```

## Common Pitfalls & Fixes

* **`BeanInstantiationException: No default constructor found`:** Java removes the implicit no-arg constructor once you write any parameterized constructor. Either add `<constructor-arg>` in XML or add an explicit `public Car() {}` constructor.
* **Stale compiled classes:** After editing constructors or setters, rebuild (`target/classes`) before re-running `App`.
* **Circular dependencies:** `A -> B -> A` can fail during startup depending on injection style; prefer refactoring shared responsibilities or breaking cycles.

## Quick Run Checklist

1. Confirm bean `id` and `class` names match package/class names in `config.xml`.
2. Match XML wiring (`<constructor-arg>` vs `<property>`) to the Java class.
3. Rebuild the project and run `App.main`.