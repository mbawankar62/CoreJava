package com.mohit.corejava.String;

public class TotatCharacters {
	
	public static void main(String args[]) {
		
		String str = "Mohit Bawankar";
		int count = 0;
		
		for(int i = 0 ; i < str.length();i++) {
			if(str.charAt(i) != ' ')
				count++ ;
		}
		
		System.out.println("String count::" +count);
		
	}

}
