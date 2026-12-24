package com.kodewala.stream2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo {
	public static void main(String[] args) {
		
		List<List<String>> data = Arrays.asList(Arrays.asList("Banglore","chennai","Hyderabad","Mumbai","Pune"),
				Arrays.asList("kolkata","New Delhi","Ahmedabad","Jaipur","Lucknow"),
				Arrays.asList("Bhopal","indore","Kochi","Mysore"));
		
		System.out.println(data);
		System.out.println(data.stream().flatMap(list -> list.stream()).collect(Collectors.toList()));
		
	}
}
 //flatMap -> it converts the data from 2D array to 1D