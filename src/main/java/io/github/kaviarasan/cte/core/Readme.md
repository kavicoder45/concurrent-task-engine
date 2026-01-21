## What is this module?
This module contains the core domain model and lifecycle management for tasks in the CTE (Common Task Engine) system.

## Revise the enum in java. 
In short enum is an enumeration, a special data type that enables for a variable to be a set of predefined constants. The enum in Java is used to define a collection of constants that can be used to represent a fixed set of values.
### Example of Enum in Java

```java
public enum Day {
    SUNDAY,
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY
}
```
when we run the above code, it will create an instance of Day and assign it to every constant defined in the enum.
eg:
```java
public static final Day SUNDAY = new Day("SUNDAY",0);
public static final Day MONDAY = new Day("MONDAY",1);
public static final Day TUESDAY = new Day("TUESDAY",2);

private Day(String name, int ordinal) {
    super(name, ordinal);
}

...
```
here we didn't pass the constructor but java compiler internally creates a private constructor for the enum and assigns the values to the constants.
we can override the toString() method to return a custom string representation of the enum constant.so whenever we print the Day.SUNDAY it will call the toString() method and return "SUNDAY".

##Usage of Enum
- Enums are used when we have a fixed set of related constants. For example, we can use enums to represent the days of the week, months of the year, directions (NORTH, SOUTH, EAST, WEST), etc. Enums provide type safety, meaning that we can only assign valid values to variables of the enum type. This helps to prevent errors and makes the code more readable and maintainable.

### Example of Enum with Methods and Fields

```java
enum OrderStatus {
    PENDING("Order received, waiting for payment."),
    SHIPPED("Order has left the warehouse."),
    DELIVERED("Order reached the customer."),
    CANCELLED("Order was cancelled.");

    private final String description;

    // Constructor (must be private)
    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}

public class Main {
    public static void main(String[] args) {
        OrderStatus currentStatus = OrderStatus.SHIPPED;

        System.out.println("Status: " + currentStatus);
        System.out.println("Detail: " + currentStatus.getDescription());

        // Using in a Switch statement (very common)
        switch (currentStatus) {
            case PENDING -> System.out.println("Alert: Notify warehouse.");
            case SHIPPED -> System.out.println("Alert: Send tracking email.");
            case DELIVERED -> System.out.println("Alert: Ask for review.");
            case CANCELLED -> System.out.println("Alert: Refund initiated.");
        }
    }
}
```

----
## About Interface in java 
In Java, variables declared inside an interface are implicitly public, static, and final. This means they are essentially constants and cannot be changed by implementing classes or treated as instance variables.
Key Characteristics of Interface Variables:
 - public: The variable can be accessed from anywhere, across different classes and packages.
 - static: The variable belongs to the interface itself, not to any specific object (instance) of a class that implements the interface. You access it using the interface name (e.g., MyInterface.MY_CONSTANT).
 - final: Once a value is assigned during declaration, it cannot be changed later. This ensures data consistency across all implementations. 
###  Important Rules
- Initialization is Mandatory: All variables in an interface must be initialized at the time of declaration, otherwise, you will get a compile-time error.
- Keywords are Optional: You do not need to explicitly use the public, static, or final keywords; the compiler adds them automatically. 

---
### AtomicReference

`AtomicReference` is a class in the `java.util.concurrent.atomic` package that provides an object reference variable which can be read and written atomically. It is part of the Java Concurrency API and is used to manage shared mutable data in a thread-safe manner without using explicit synchronization (like `synchronized` blocks or methods).
#### Key Features of AtomicReference:
1. Atomic Operations: `AtomicReference` provides atomic operations for getting and setting the reference value
2. Compare-And-Set (CAS): It supports a compare-and-set operation, which allows you to update the reference only if it currently holds a specific expected value. This is useful for implementing non-blocking algorithms.
3. Thread Safety: `AtomicReference` is designed to be used in multi-threaded environments
   Feature	AtomicReference	synchronized
   Logic	status.compareAndSet(expected, new)	if (status == expected) { status = new; }
   Atomic Unit	Handled by the CPU Hardware (CAS instruction).	Handled by the JVM Software (Locking).
   Efficiency	Extremely fast for simple updates.	Slower because threads must be "parked" and "unparked."

## Architecture Overview
![img.png](img.png)