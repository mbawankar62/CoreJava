package com.mohit.corejava.map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlatMap {

		public static void main(String[] args) {
			
			List<Integer> list1= Arrays.asList(1,2,3,4);
			List<Integer> list2= Arrays.asList(5,6,7,8);
			
			List<List<Integer>> list3= Arrays.asList(list1,list2);
			System.out.println("List of List::"+list3);
			List<Integer> flatMap = list3.stream().flatMap(e->e.stream()).collect(Collectors.toList());
			System.out.println("flatmap::"+flatMap);
			
			List<Integer> flatMap2 = list3.stream().flatMap(e->e.stream()).filter(a->a > 3).collect(Collectors.toList());
			System.out.println("flatmap::"+flatMap2);
			ArrayList<Integer> merge = new ArrayList<Integer>();
	        merge.addAll(list1);
	        merge.addAll(list2);
	        System.out.println(merge);
	        
			String s = "Hello Java";
			Stream<String> stream = Arrays.stream(s.split(""));
			
			List<String> inputList = Arrays.asList(s.split(""));
			Map<String, Long> collect = inputList.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
			System.out.println(collect);
			
			
			Map<String, Long> collect2 = stream.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
			System.out.println(collect2);
		

	}


}
