package com.mohit.corejava.functionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FunctionExample {

	 public static void main(String[] args) {
		 
	        Function<String, Integer> stringToLength = str -> str.length();
	        System.out.println(stringToLength.apply("Hello")); // 5
	        
	        
	        Function<Integer, Integer> multiplyBy2 = x -> x * 2;
	        Function<Integer, Integer> add10 = x -> x + 10;

	        Function<Integer, Integer> result = multiplyBy2.andThen(add10); // (x * 2) + 10
	        System.out.println(result.apply(5)); // (5 * 2) + 10 = 20

	        Function<Integer, Integer> composed = multiplyBy2.compose(add10); // multiplyBy2(add10(x))
	        System.out.println(composed.apply(5)); // (5 + 10) * 2 = 30

	        //BiFunction<T, U, R> — Two Inputs, One Output
	        BiFunction<String, Integer, String> repeat = (s, n) -> s.repeat(n);
	        System.out.println(repeat.apply("Hi", 3)); // HiHiHi
	        
	        
	        //Common Use in Streams
	        //Function<T, R> is a functional interface used to transform data:
	        //Takes an input of type T
	        //Returns a result of type R
	        
	        //For data transformation (e.g., mapping one type to another)
	        //In stream operations (map, collect)
	        //For composing operations using .andThen() or .compose()
	        List<String> names = Arrays.asList("Tom", "Jerry", "Spike");
	        Function<String, Integer> nameLength = name -> name.length();
	        List<Integer> lengths = names.stream()
	                                     .map(n -> n.length())
	                                     .collect(Collectors.toList());
	        System.out.println(lengths); // [3, 5, 5]
	        
	    }
}
