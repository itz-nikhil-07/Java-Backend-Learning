package com.kodewala.collection3;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
 * author Nikhil
 * here we getting started with Iterator 
 */

public class Driver {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();

		list.add("Blr");
		list.add("mysore");
		list.add("hyd");
		list.add("mumbai");
		list.add("jaipur");
		list.add("chennai");

		// processing --> business logic
		for (String city : list) {
			if (city.startsWith("m")) {
				System.out.println(city);
			}
		}
		
		//java 8 onwards --> Stream API 
		//the purpose of using stream API is to process the data as collection only stores the data 
		Stream<String> stream = list.stream(); //converting collection to stream
		 
		// Transformed all the element to lower case
		Stream<String> transformedStream = stream.map(city -> city.toLowerCase());
		
		//find the city starts with "m"
		Stream<String> filteredStream = transformedStream.filter(c -> c.startsWith("m"));
		
		List<String> result = filteredStream.collect(Collectors.toList());
		System.out.println(result);
	}

}