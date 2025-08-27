package com.mohit.corejava;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public class ShrikantTest {

	private ShrikantTest(int i) {
		System.out.println(i);
	}
	
	public ShrikantTest() {
		System.out.println(100);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		LocalDate date = LocalDate.of(2016, 11, 13);
//		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(("dd/MMM/yyyy")
//,Locale.UK);
//		
//		System.out.println(date.format(formatter));
		
//		int j;
//		for(j=1;j<=12;j+=2) {
//			if(j==8) {
//				System.out.println(j);
//				break;
//			}
//		}
//		
//		ShrikantTest sk = new ShrikantTest();
//		List<Integer> set = new ArrayList<>();
//		set.add(70);
//		set.add(80);
//		sk.m1(set);
//		
//		
//	private void m1(List<T> set) {
//		m2(set1);
//	}
//	
//	private<T> void m2() {
//		
//	}
		
//		String str = null ;
//		for(int i = 0 ; i <3 ; i++) {
//			str = str+1;
//			System.out.println(str);
//		}
		
//		try {
//			System.out.println("oooo+IT");
//			throw new NullPointerException("Hello");
//		}catch(Exception e) {
//			System.out.println("Error");
//		}
		
//		Stream stream = Stream.of(1,2,3,4,5);
//		stream.reduce((a,b)-> a + b).ifPresent(System.out::println);
		
		ShrikantTest demo = new ShrikantTest(200);
		
}

}
