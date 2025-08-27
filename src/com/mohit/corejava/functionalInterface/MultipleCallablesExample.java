package com.mohit.corejava.functionalInterface;

import java.util.concurrent.*;
import java.util.*;

public class MultipleCallablesExample {

    public static void main(String[] args) throws Exception {

        // Create a fixed thread pool
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // List of Callable tasks
        List<Callable<String>> tasks = new ArrayList<Callable<String>>();

        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            tasks.add(new Callable<String>() {
                @Override
                public String call() throws Exception {
                    Thread.sleep(500); // simulate work
                    return "Task " + taskId + " completed by " + Thread.currentThread().getName();
                }
            });
        }
        
        /*
         //Lambda expression
        tasks.add(() -> {
            Thread.sleep(300);
            return "Lambda Task " + id + " done by " + Thread.currentThread().getName();
        }); */

        // Submit all tasks at once
        List<Future<String>> results = executor.invokeAll(tasks);

        // Print results
        for (Future<String> future : results) {
            System.out.println(future.get());
        }

        executor.shutdown();
    }
}

