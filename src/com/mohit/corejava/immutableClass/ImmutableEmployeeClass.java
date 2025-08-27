package com.mohit.corejava.immutableClass;

import java.util.Date;
import java.util.*;

/*
   Steps to Make a Class Immutable
	1.Make the class final so it can't be subclassed.
	2.Make all fields private and final.
	3.Don't provide setters.
	4.Initialize all fields via constructor only.
	5.If fields are mutable objects, return a defensive copy from getters
	 							(instead of returning the original object).
*/

class Address {
	// implements Cloneable {
	private final String city;

	public Address(String city) {
		this.city = city;
	}

	public String getCity() {
		return city;
	}

	//We don't need to override clone() in the Address class because we already
	//have a copy constructor, which is:
	// Copy constructor for deep copy
	public Address(Address other) {
		this.city = other.city;
	}

	// clone method for defensive copying
	//Deep Copy
	//	@Override
	//	public Object clone() {
	//		return new Address(this);
	        //Address copy = (Address) address.clone();

	//	}

	//Shallow copy
	// public Object clone() throws CloneNotSupportedException {
	// return super.clone();
	// }

	@Override
	public String toString() {
		return "Address{city='" + city + "'}";
	}
}

public final class ImmutableEmployeeClass {

	private final String empName;
	private final int id;
	private final Date joinDate;
	private final Address address;

	private final List<String> phoneNumbers;
	private final Map<String, String> metadata;

	public ImmutableEmployeeClass(String name, int id, Date joinDate, Address address, List<String> phoneNumbers,
			Map<String, String> metadata) {
		this.empName = name;
		this.id = id;
		this.joinDate = new Date(joinDate.getTime()); // Defensive copy to protect internal state
		this.address = new Address(address); // deep copy
		this.phoneNumbers = new ArrayList<>(phoneNumbers); // defensive copy
		this.metadata = new HashMap<>(metadata); // defensive copy
	}

	public String getName() {
		return empName;
	}

	public int getId() {
		return id;
	}

	public Date getJoinDate() {
		// Return a defensive copy to prevent modification
		return new Date(joinDate.getTime());
	}

	// clone the address object
	public Address getAddress() {
		return new Address(address); // defensive copy
	}

	// clone the address object
	// public Address getAddress() throws CloneNotSupportedException {
	// return (Address) address.clone();
	// }

	// deep copy the list of phone numbers
	public List<String> getPhoneNumbers() {
		return new ArrayList<>(phoneNumbers);
	}

	// deep copy the map of metadata
	public Map<String, String> getMetadata() {
		return new HashMap<>(metadata);
	}

	public static void main(String[] args) {

		Date date = new Date();
		Address address = new Address("Mumbai");

		List<String> phoneNumbers = new ArrayList<>();
		phoneNumbers.add("123345");
		phoneNumbers.add("67890");
		Map<String, String> metadata = new HashMap<>();
		metadata.put("hobby", "Watching Movies");

		ImmutableEmployeeClass emp = new ImmutableEmployeeClass("Alice", 101, date, address, phoneNumbers, metadata);

		System.out.println("Original Name: " + emp.getName());
		System.out.println("Original Id: " + emp.getId());
		System.out.println("Original Address: " + emp.getAddress());
		System.out.println("Original PhoneNumber " + emp.getPhoneNumbers());
		System.out.println("Original metadata: " + emp.getMetadata());
		System.out.println("Original Join Date: " + emp.getJoinDate()); // Original date
		System.out.println("Original City: " + emp.getAddress().getCity());

		// Try to modify external Date
		date.setTime(0);
		// modifications
		System.out.println("After modifying Phone No.: " + emp.getPhoneNumbers().add("1234000000"));
		System.out.println("After modifying original metadata: " + emp.getMetadata().put("skill", "Java"));
		System.out.println("After modifying original metadata: " + emp.getMetadata().put("designation", "HR"));
		System.out.println("After modifying original date: " + emp.getJoinDate()); // unchanged
		// Try to modify Address
		address = new Address("Delhi");
		System.out.println("After modifying original address: " + emp.getAddress().getCity()); // still "Mumbai"
	}
}
