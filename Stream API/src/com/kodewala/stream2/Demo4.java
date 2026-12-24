package com.kodewala.stream2;

import java.util.Arrays;
import java.util.List;

public class Demo4 {
	public static void main(String[] args) {

		List<String> input = Arrays.asList("Hyderabad", "Mumbai","Banglore", "Chennai");

		input.stream().sorted().forEach(w -> System.out.println(w));
		
		//custom sorting on the basis of length of inputs
		input.stream().sorted((a,b) -> b.length() - a.length()).forEach(w -> System.out.println(w));
	}

}
//Sorting arranges the data in natural ascending order 