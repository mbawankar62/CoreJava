package com.mohit.corejava.singletone;

import java.lang.reflect.Constructor;

enum EnumTest1 {

	INSTANCE;

	private EnumTest1() {
		System.out.println("Inside Private Constructor");
	}
}

public class BreakSingletone_withEnum {

	public static void main(String[] args) throws Exception, SecurityException {
		
		EnumTest1 obj1= EnumTest1.INSTANCE;
		System.out.println("obj1 hashcode :: "+obj1.hashCode());
		
		/*
		 class com.mohit.corejava.singletone.BreakableSingletone cannot access a member of
		 class com.mohit.corejava.singletone.BreakSingleton with modifiers "private"
		 at java.base/jdk.internal.reflect.Reflection.newIllegalAccessException(Reflection.java:392)
		 So need to add constructor.setAccessible(true)
		 */
		Constructor<BreakSingletone_withEnum> constructor=BreakSingletone_withEnum.class.getDeclaredConstructor();
		constructor.setAccessible(true); 
		
		BreakSingletone_withEnum obj2=(BreakSingletone_withEnum)constructor.newInstance();
		System.out.println("obj2 hashcode :: "+obj2.hashCode());
	}

}

