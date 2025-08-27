package com.mohit.corejava.functionalInterface;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Collectors;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class ConsumerExample {

	public static void main(String[] args) {
		
		//The consumer interface of the functional interface is the one that accepts
		//only one argument
        Consumer<String> printConsumer = s -> System.out.println("Hello, " + s);
        printConsumer.accept("Mohit");  // Output: Hello, Mohit
        
        //forEach
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        Consumer<String> printName = name -> System.out.println("Name: " + name);
        names.forEach(printName);
        
        //andThen
        Consumer<String> first = s -> System.out.println("First: " + s);
        Consumer<String> second = s -> System.out.println("Second: " + s.toUpperCase());
        first.andThen(second).accept("hello");
        // Output:
        // First: hello
        // Second: HELLO       
        
        //Custom Object example
        Employee emp = new Employee("John", 50000);
        Consumer<Employee> printDetails = e -> System.out.println("Employee Name: " + e.name + ", Salary: " + e.salary);
        printDetails.accept(emp);
        
        Consumer<Employee> bonusSal = emp1 -> emp.salary += 10000;
        bonusSal.accept(emp);
        System.out.println(emp.name + " new marks: " + emp.salary);  
        
        //In Java, BiConsumer<T, U> is a functional interface introduced in Java 8. 
        //It represents an operation that takes two input arguments and returns no result.
        BiConsumer<String, Integer> printInfo = (name, salary) ->
        System.out.println(name + " salary is " + salary);
        printInfo.accept("Mohit", 250000);
        
        //BiConsumer with Map (Key + Value)
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 85);
        scores.put("Bob", 92);
        BiConsumer<String, Integer> printEntry = (name, score) ->
            System.out.println("Name: " + name + ", Score: " + score);
        scores.forEach(printEntry);
        
        //Predicates
        List<String> names_1 = Arrays.asList("Alice", "Bob", "Andrew", "Charlie");
        names_1.stream().filter(s->s.startsWith("A")).collect(Collectors.toList());
        
    }
}
