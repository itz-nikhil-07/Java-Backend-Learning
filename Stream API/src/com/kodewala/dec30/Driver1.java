package com.kodewala.dec30;

import java.util.Arrays;
import java.util.List;

public class Driver1 {
	public static void main(String[] args) {

		List<String> cities = Arrays.asList("Delhi", "Mumbai", "Bengaluru", "Hyderabad", "Chennai", "Ahmedabad",
				"Jaipur", "Lucknow", "Bhopal", "Indore", "Rewa");

		cities.parallelStream().map(c -> c.toUpperCase())
				.forEach(city -> System.out.println(city + " executed by - " + Thread.currentThread().getName()));

	}
}
//learning the parallel stream and their working like how they divide the work in multiple chunks to get the work done 
//by multiple threads at a time. 