package com.kodewala.HashSet1;

import java.util.HashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		
		Employee e1 = new Employee("Nikhil","Dwivedi");
		Employee e2 = new Employee("Daadu","Singh");
		
		System.out.println(e1.equals(e2));
		System.out.println(e1.hashCode() + " " + e2.hashCode());
		
		Set<Employee> set = new HashSet<Employee>();
		set.add(e1);
		set.add(e2);
		System.out.println(set.size());
	}

}
