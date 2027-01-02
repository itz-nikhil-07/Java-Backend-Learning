package com.kodewala.TreeSet1;

import java.util.*;
import java.util.TreeSet;

public class Driver {
	public static void main(String[] args) {

		Employee e1 = new Employee("iphone", "electronic");
		Employee e2 = new Employee("iphone", "electronic");
		Employee e3 = new Employee("iphone", "electronic");
		Employee e4 = new Employee("LG23", "electronic");
		Employee e5 = new Employee("Samsung", "electronic");

		Set<Employee> set = new TreeSet<Employee>();

		set.add(e1);
		set.add(e2);
		set.add(e3);
		set.add(e4);
		set.add(e5);

		System.out.println(set);
	}
}