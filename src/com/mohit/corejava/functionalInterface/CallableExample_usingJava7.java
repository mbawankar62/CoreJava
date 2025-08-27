package com.mohit.corejava.functionalInterface;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * It is a generic interface with a single method: call().
 * It returns a result and can throw checked exceptions.
 * You need to use it with an ExecutorService.
 * Submit tasks to an ExecutorService and manage them asynchronously with Future
 * 	When to Use Callable
 * 		You use Callable when:
 *	You want to run background tasks and get the result later.
 *	You need concurrent or parallel execution of operations.
 *	You're working with APIs like ExecutorService or thread pools.
 * 
 * 
 * @author MOHIT
 *
 */
public class CallableExample_usingJava7 {

    public static void main(String[] args) throws Exception {

        // Create a Callable using an anonymous inner class
        Callable<String> task = new Callable<String>() {
            @Override
            public String call() throws Exception {
                Thread.sleep(1000); // Simulate a long-running task
                return "Callable: Task completed by thread - " + Thread.currentThread().getName();
            }
        };
        
        // Lambda for Callable
        /*
        Callable<String> task = () -> {
            Thread.sleep(1000);
            return "Callable: Task done in thread - " + Thread.currentThread().getName();
        }; */

        // Starting the thread
        //Thread thread = new Thread(task);
        //thread.start();
        
        // Create a thread pool with 1 thread
        ExecutorService executor = Executors.newSingleThreadExecutor();

        // Submit the task and receive a Future object
        Future<String> future = executor.submit(task);

        System.out.println("Main thread is doing something else...");

        // Get the result (blocks until the task is done)
        try {
            String result = future.get(); // this will throw ExecutionException
            System.out.println(result);
        } catch (ExecutionException e) {
            System.err.println("Caught exception from task: " + e.getCause().getMessage());
        } catch (InterruptedException e) {
            System.err.println("Thread was interrupted");
        }
        // Shut down the executor
        executor.shutdown();
    }
}

