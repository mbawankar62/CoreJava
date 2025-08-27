package com.mohit.corejava.interview;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CapgeminiTest {

	public static void main(String[] args) {
		
		Addition addition= (a,b) -> a+b ;
		
		System.out.println(addition.add(1, 2));
		
		String s= "My Name is Mohit";
		
		Map<String, Long> collect = Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println("Frequency of each char::"+collect);
		
		Set<String> set = new LinkedHashSet<>(Arrays.asList(s.split("")));
		System.out.println(set);
		
	}

}

@FunctionalInterface
interface Addition {

	int add(int a, int b);
	//int add1(int a, int b);
}