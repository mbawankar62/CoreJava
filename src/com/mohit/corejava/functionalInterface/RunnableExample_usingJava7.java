package com.mohit.corejava.functionalInterface;


/**
 * It is a functional interface with a single method: run().
 * It does not return a result and cannot throw a checked exception.
 * Used when you want to perform some task in a thread but don’t need a result.
 * @author MOHIT
 *
 */

class RunnableThread implements Runnable 
{    
      // Method to start Thread
      @Override
    public void run()
    {
          String str = "Runnable Interface Implementation Thread"
                      + " is Running Successfully";
        System.out.println(str);
    }

}
public class RunnableExample_usingJava7 {

    public static void main(String[] args) {
        
    	  RunnableThread g2 = new RunnableThread();
          Thread t2 = new Thread(g2);
          t2.start(); 
            
        // Using an anonymous inner class
        Runnable task = new Runnable() {
            @Override
            public void run() {
                System.out.println("Runnable: Task is running in thread - " + Thread.currentThread().getName());
            }
        }; 

        // Starting the thread
        Thread thread = new Thread(task);
        thread.start();

        System.out.println("Main thread: " + Thread.currentThread().getName());
        
        //Using Java 1.8
        Runnable runnable = () -> System.out.println("Runnable: Running in thread using lambda-1 " + Thread.currentThread().getName());
        new Thread(runnable).start();
        
        Runnable runnable2 = () -> System.out.println("Runnable: Running in thread using lambda-2 " + Thread.currentThread().getName());
        new Thread(runnable2).start();
        
        //multithread examples
        Runnable task1 = new Runnable() {
            public void run() {
                System.out.println("Task 1 is running...");
            }
        };

        Runnable task2 = new Runnable() {
            public void run() {
                System.out.println("Task 2 is running...");
            }
        };
        
        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);

        thread1.start();
        thread2.start();
    }
}
