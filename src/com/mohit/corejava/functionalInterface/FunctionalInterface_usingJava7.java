package com.mohit.corejava.functionalInterface;

//Define a functional interface
//@FunctionalInterface
interface MyFunctionalInterface {
	//abstract method
	void sayMessage(String message);
	
	 // Default method 1
    default void greet() {
        System.out.println("Hello from default method!");
    }

    // Default method 2
    default void farewell() {
        System.out.println("Goodbye from another default method!");
    }

    // Static method 1
    static void info() {
        System.out.println("Static method: This is a functional interface.");
    }

    // Static method 2
    static void author() {
        System.out.println("Static method: Created by Mohit.");
    }
}

public class FunctionalInterface_usingJava7 {

	public static void main(String[] args) {

		// Implement the functional interface using an anonymous inner class
		MyFunctionalInterface obj = new MyFunctionalInterface() {
			@Override
			public void sayMessage(String message) {
				System.out.println("Message without lambda: " + message);
			}
		};
		
		 // Lambda expression for the functional interface
        MyFunctionalInterface obj1 = (message) -> {
            System.out.println("Message with lambada: " + message);
        };

		// Call the method
		obj.sayMessage("Hello from functional interface without lambda!");
		obj1.sayMessage("From lambda function");
		// Call the default methods
        obj.greet();
        obj.farewell();

        // Call the static methods (using interface name)
        MyFunctionalInterface.info();
        MyFunctionalInterface.author();
	}
}
