package com.mohit.corejava.interview;

public class Concentrix3_1 {

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1,"Mohit");
		Employee e2 = new Employee(1,"Mohit");
		
		if(e1==e2)
			System.out.println("== true");
		else
			System.out.println("== false");

		if(e1.equals(e2))
			System.out.println("equals true");
		else
			System.out.println("equals false");
	}

}
