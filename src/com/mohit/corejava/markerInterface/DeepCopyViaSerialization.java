package com.mohit.corejava.markerInterface;

import java.io.*;
import java.util.*;

class AddressD implements Serializable {
	private static final long serialVersionUID = 1L;
	String city;

	public AddressD(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return city;
	}
}

class PersonD implements Serializable {
	private static final long serialVersionUID = 1L;
	String name;
	AddressD address;

	public PersonD(String name, AddressD address) {
		this.name = name;
		this.address = address;
	}

	// Deep copy via serialization
	public PersonD deepCopy() throws IOException, ClassNotFoundException {
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		ObjectOutputStream out = new ObjectOutputStream(bos);
		out.writeObject(this);
		out.flush();
		ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
		ObjectInputStream in = new ObjectInputStream(bis);
		return (PersonD) in.readObject();
	}

	@Override
	public String toString() {
		return name + " lives in " + address;
	}
}

public class DeepCopyViaSerialization {
	public static void main(String[] args) throws Exception {
		AddressD address = new AddressD("Delhi");
		PersonD original = new PersonD("Alice", address);

		PersonD deepCopied = original.deepCopy();

		// Modify original
		address.city = "Mumbai";

		System.out.println("Original: " + original); // Alice lives in Mumbai
		System.out.println("Deep Copy: " + deepCopied); // Alice lives in Delhi
	}
}
