package com.kodewala.HashSet1;

public class Employee {

	String name;
	String lastName;

	public Employee(String name, String lastName) {
		super();
		this.name = name;
		this.lastName = lastName;
	}
	
	@Override
	public boolean equals(Object e2) {
		System.out.println("Employee.equals()....");
		Employee emp2 = (Employee) e2;
		boolean result = emp2.name.equals(this.name) && emp2.lastName.equals(this.lastName);
		return result;
	}
}
