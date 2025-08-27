package com.mohit.corejava;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class MissingInteger_Interview {
	
	public static void main(String args[]) {
		
		List<Integer> list = Arrays.asList(11,12,13,15,17,11);
		
		//If 1 Value is Missing and list is consecutive 1....n
		int n= list.size()+1;
		int totalSum = n*(n+1)/2;
		//System.out.println("totalSum::"+totalSum);
		int newSum =0;
		
		for(Integer intValue: list) {
			newSum+= intValue;
		}
		//System.out.println("newSum::"+newSum);
		
		int missing_Value  = totalSum - newSum;
		//System.out.println("missing value ="+missing_Value);

		int arr[] = {1, 2, 4, 6, 3, 7, 8};
		
		int lenght =arr.length;
		int arrSum = 0;
		for(int j = 0 ; j < lenght ; j++) {
			arrSum += arr[j];
		}
		System.out.println("Sum Of arrays ="+arrSum);
		
		int maxValue = Arrays.stream(arr).max().getAsInt();
		int expectedSum = maxValue*(maxValue+1)/2 ;
		int actualSum = Arrays.stream(arr).sum();
		int missingValue = expectedSum - actualSum ;
		//System.out.println("missingValue using java8 ::"+missingValue);	
		
		//ways to convert array to list
		List<Integer> list_1 = Arrays.stream(arr) // IntStream
                .boxed()     // Convert int to Integer
                .collect(Collectors.toList());
                //.toList();   // Collect into List (Java 16+)

		List<Integer> list_2 = new ArrayList<>();
		for (int num : arr) {
			list_2.add(num);
		}
		
		/*   --------------------------------     */
		
		int max = Collections.max(list); // Find upper bound
        int min = Collections.min(list); // Optional: lower bound

        //or we can find min and max
        int minVal = list.get(0);
        int maxVal = list.get(0);
        
        for(int i : list) {
        	if(i < minVal) {
        		minVal = i ;
        	}
        	if(i > maxVal) {
        		maxVal = i ;
        	}
        	
        }
        
        Set<Integer> set = new HashSet<>(list); // For O(1) lookup
        System.out.println("Values inside List- "+list);
        System.out.println("Values inside Set- "+set);

        for (int i = min; i <= max; i++) {
            if (!set.contains(i)) {
                System.out.println("Missing number: " + i);
            }
        }
        
        /*   --------------------------------     */
        //total sum of given List
        int totalSum1 = 0;
        for (Integer num : list) {
        	totalSum1 += num;
        }

        System.out.println("Total Sum: " + totalSum1);
        
        //Using Java 8
        int totalSum2 = list.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Total Sum: " + totalSum2);

        /*   --------------------------------     */
        
        
	}

}
