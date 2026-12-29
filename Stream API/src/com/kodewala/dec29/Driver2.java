package com.kodewala.dec29;

import java.util.Arrays;
import java.util.*;

class Employee {
	int id;
	String emp;
	long salary;

	public Employee(int id, String emp, long salary) {
		super();
		this.id = id;
		this.emp = emp;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmp() {
		return emp;
	}

	public void setEmp(String emp) {
		this.emp = emp;
	}

	public long getSalary() {
		return salary;
	}

	public void setSalary(long salary) {
		this.salary = salary;
	}
}

public class Driver2 {
	public static void main(String[] args) {

		Employee d1 = new Employee(123, "Nikhil", 1000l);
		Employee d2 = new Employee(1234, "Daadu", 2000l);
		Employee d3 = new Employee(1235, "Amit", 3000l);

		List<Employee> list = Arrays.asList(d1, d2, d3);

		list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).limit(1)
				.forEach(w -> System.out.println(w.getSalary() + "," + w.getEmp()));
	}
}