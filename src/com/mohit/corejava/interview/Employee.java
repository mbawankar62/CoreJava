package com.mohit.corejava.interview;

import java.util.Objects;


public class Employee {

	private int EmpId;
	private String EmpName;
	
	public int getEmpId() {
		return EmpId;
	}
	public void setEmpId(int empId) {
		EmpId = empId;
	}
	public String getEmpName() {
		return EmpName;
	}
	public void setEmpName(String empName) {
		EmpName = empName;
	}
	
	public Employee(int empId, String empName) {
		super();
		EmpId = empId;
		EmpName = empName;
	}
	
	@Override
	public String toString() {
		return "Employee [EmpId=" + EmpId + ", EmpName=" + EmpName + "]";
	}
	/*
	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		return super.equals(obj);
	}
	
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return super.hashCode();
	}*/
	/*
	@Override  
	public boolean equals(Object obj)   
	{  
		if (obj == null)   
			return false;  
		if (obj == this)  
			return true;  
		
		//return this.EmpId == 
	}  */
	
	@Override
	public int hashCode() {
		return Objects.hash(EmpId);
	}
	
	
}
