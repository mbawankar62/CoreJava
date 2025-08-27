package com.mohit.corejava.markerInterface;

class Address {
	String city;

	Address(String city) {
		this.city = city;
	}
}

class Person implements Cloneable {
	String name;
	Address address;

	Person(String name, Address address) {
		this.name = name;
		this.address = address;
	}

	// Shallow copy
	/*
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone(); // only top-level object is copied
	}*/
	
	// Deep copy implementation
    @Override
    protected Object clone() throws CloneNotSupportedException {
        Address clonedAddress = new Address(this.address.city);
        return new Person(this.name, clonedAddress);
    }
}

public class ShallowAndDeepCopyExample {

	public static void main(String[] args) throws CloneNotSupportedException {
		Address address = new Address("New York");
		Person p1 = new Person("John", address);

		Person p2 = (Person) p1.clone(); // shallow and deep copy happening here

		System.out.println(p1.address.city); // New York
		System.out.println(p2.address.city); // New York

		p2.address.city = "Los Angeles"; // modify cloned object's address

		// Affects both objects in shallow copy because address is shared
		//but in deep copy p2 will give Los Angeles
		System.out.println(p1.address.city); // shallow -->Los Angeles deep -->  New York
		System.out.println(p2.address.city); // Los Angeles
	}
}
