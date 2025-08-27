package com.mohit.corejava.interview;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstRepeatativeChar {
	

	//using Set
	public static char getFirstString(char arr[]) {

		HashSet<Character> set = new HashSet<>();

		for (int i = 0; i <= arr.length - 1; i++) {
			
			char c = arr[i];
			
			if (set.contains(c))
				return c;
			else
				set.add(c);
		}
		return '\0';

	}
	
	/*
	public static int getFirstRepeatedChar(String str) {
		
		for(int i = 0 ;i<=str.length() ;i++) {
			
			for(int j = i+1 ; j<=str.length();j++) {
				
				if(str.charAt(i) == str.charAt(j)) {
					
					return i;
				}
			}
		}
		
		return -1;
	}*/
	
	
	public static void main(String[] args) {
		
//https://stackoverflow.com/questions/72081687/find-first-repeated-character-in-a-string-using-java-8-or-streams
		
	    String input = "ABCDEBAC";
	    //1st way
	    Set<Integer> set = new HashSet<>();
	 
	    OptionalInt first = input.chars().filter(i -> !set.add(i)).findFirst();
	            
	    if (first.isPresent()) {
	            System.out.println((char) first.getAsInt());
	     } 
	    
	     //2nd Way
	      char[] arr = input.toCharArray(); 
	      System.out.println("getFirstString::"+getFirstString(arr)); 
	      System.out.println("--"+'\0');
	      
	      //3rd way
	     //int i = getFirstRepeatedChar(input);
	     //System.out.println("getFirstRepeatedChar::"+input.charAt(i)); 
	      
	   //logically not correct     
	   LinkedHashMap<String, Long> collect = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new ,Collectors.counting()));
	   Optional<Entry<String, Long>> findFirst = collect.entrySet().stream().filter(e->e.getValue() > 1).findFirst();
	   System.out.println(findFirst);
		
	}
	

}
