package com.mohit.corejava.functionalInterface;

import java.util.function.Supplier;

public class SupplierExample {

	public static void main(String[] args) {
        Supplier<String> supplyGreeting = () -> "Hello, World!";
        System.out.println(supplyGreeting.get()); // Output: Hello, World!
    }
}
