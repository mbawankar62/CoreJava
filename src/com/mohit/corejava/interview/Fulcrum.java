package com.mohit.corejava.interview;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class Fulcrum {

	public static void main(String[] args) {
		
		Map<String,Integer> map = new HashMap<>();
		map.put("Rakesh", 31);
		map.put("Suresh", 32);
		map.put("Ram", 38);
		map.put("Sham", 37);
		
		Map<String, Integer> sortedByValue = map.entrySet().stream().sorted(Map.Entry.comparingByValue())
         		.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		
	
		List<Entry<String, Integer>> sortedByValue1 = map.entrySet().stream().sorted((Map.Entry.comparingByValue())).collect(Collectors.toList());
		
		
		System.out.println(sortedByValue);
		System.out.println("sortedByValue::"+sortedByValue1);
		//map.entrySet().stream().sorted(Comparator.comparing(Employee::getAge)).collect(Collections.tolist);
		
	  //map.entrySet().stream().filter(e->e.getValue() > e.getValue()).collect(Collectors.toList()).forEach(s->System.out.println("Output"));
		
	}

}
