package com.mohit.corejava.singletone;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.mohit.corejava.list.UnmodifiableList;

class Employee {

	private static Employee emp = null;

	private String name;
	private String address;
	private List<User> users;

	private Employee() {

	}

	public static Employee getInstance() {

		if (emp == null)
			synchronized (Employee.class) {
				if (emp == null) {
					emp = new Employee();
				}
			}

		return emp;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<User> getUsers() {
		return users;
	}

	public void setUsers(List<User> users) {
		this.users = users;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", address=" + address + ", users=" + users + "]";
	}
	
	

}

class User {

	private String username;

	public User(String username) {
		this.username = username;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	@Override
	public String toString() {
		return "User [username=" + username + "]";
	}
	
	
}

public class SingletoneEmployee {

	public static void main(String[] args) {

		Employee emp = Employee.getInstance();
		emp.setName("Mohit");
		emp.setAddress("India");
		
		List<User> list = Arrays.asList(
			    new User("mohit_userbname"),
			    new User("Mohit2_Username")
			);
		Collections.unmodifiableList(list);
		
		//List<User> list1 = new ArrayList<User>();
		//list1.add(new User("mohit_username"));
		//emp.setUsers(list1);
		
		emp.setUsers(list);
		
		System.out.println("Employee Data 1::"+emp);
		
		List<User> users = List.of(new User("user1"), new User("user2"));
        emp.setUsers(users);
        System.out.println("Employee Data 2::"+emp);

       // System.out.println(emp.getUsers().get(0).getUsername()); // user1

        // Try to modify (this will throw UnsupportedOperationException)
        emp.getUsers().add(new User("user3")); // 
		
	}

}
