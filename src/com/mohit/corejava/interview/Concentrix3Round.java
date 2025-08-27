package com.mohit.corejava.interview;

import java.io.IOException;

public class Concentrix3Round {

	 public static void m1() throws IOException{
		 
		 System.out.println("Inside M1 Method");
		  
	  }
	  
	  public static void m2() {
	  
		   throw new RuntimeException();
	  }
	  
	 
	  //what need to do here
	  public static void m3() throws IOException  {
		
		  m1();
		
	  }
	  
	  public static void m4() {
	  
		m2();
		
	  }
	  
	public static void main(String[] args) throws Exception {
		
		m3();
		
		  
	}

}
