package com.mohit.corejava.singletone;

//Java code to explain cloning issue with singleton
class SingletonTest1 implements Cloneable {
	// public instance initialized when loading the class
	public static SingletonTest1 instance = new SingletonTest1();

	private SingletonTest1() {
		// private constructor
	}
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		/**
		 * return super.clone(); this will break singletone pattern
		 * so throw CloneNotSupportedException
		 */
		//return super.clone();
		//throw new CloneNotSupportedException();
		/**
		 * now you will get
		 * Exception in thread "main" java.lang.CloneNotSupportedException
	       at com.mohit.corejava.singletone.SingletonTest1.clone(SingletoneUsingCloning.java:16)
	       at com.mohit.corejava.singletone.SingletoneUsingCloning.main(SingletoneUsingCloning.java:23)
	       To overcome this return the same instance from the clone method. 
		 */
		
		 return instance;
	}
}

public class SingletoneUsingCloning {
	public static void main(String[] args) throws CloneNotSupportedException {
		SingletonTest1 instance1 = SingletonTest1.instance;
		SingletonTest1 instance2 = (SingletonTest1) instance1.clone();
		System.out.println("instance1 hashCode:- " + instance1.hashCode());
		System.out.println("instance2 hashCode:- " + instance2.hashCode());
	}
}