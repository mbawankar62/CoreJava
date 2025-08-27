package com.mohit.corejava;

import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(10);
        pq.add(5);
        pq.add(20);
        pq.add(1);
        while (!pq.isEmpty()) {
            System.out.println(pq.poll()); // Outputs: 1, 5, 10, 20
        }
        
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.add(10);
        maxHeap.add(5);
        maxHeap.add(20);
        maxHeap.add(1);
        while (!maxHeap.isEmpty()) {
            System.out.println("maxHeap :" +maxHeap.poll()); // Outputs: 20, 10, 5, 1
        }
    }
}

