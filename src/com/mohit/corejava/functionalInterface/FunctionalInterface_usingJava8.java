package com.mohit.corejava.functionalInterface;

//Define a functional interface
@FunctionalInterface
interface FunctionalInterfaceEx {
	
	int add(int a, int b);
	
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

public class FunctionalInterface_usingJava8 {

	public static void main(String[] args) {

	
		 // Lambda expression for the functional interface
		FunctionalInterfaceEx obj1 = (a,b) -> a+b ;
		FunctionalInterfaceEx obj2 = (a,b) -> { return a+b ;} ;
		obj1.add(5, 10);
		obj2.add(10,20);

		FunctionalInterfaceEx obj3 = new FunctionalInterfaceEx(){

			@Override
			public int add(int a, int b) {
				
				return a+b;
			}
			
		};
		
		obj3.add(10, 60);
		
		// Call the default methods
        obj1.greet();
        obj1.farewell();

        // Call the static methods (using interface name)
        MyFunctionalInterface.info();
        MyFunctionalInterface.author();
        
        Runnable r = new Runnable() {
			@Override
			public void run() {
				System.out.println("Anonymous class");
			}
		};
		
		Thread th = new Thread(r);
		th.start();
		
		Runnable r2 = () -> System.out.println("lambda run method");
		Thread th1 = new Thread(r2);
		th1.start();
		
		Thread th3 = new Thread(() -> System.out.println("lambda run method"));
		th3.start();

	}
}
