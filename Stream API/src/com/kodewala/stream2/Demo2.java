package com.kodewala.stream2;

import java.util.Arrays;
import java.util.List;

public class Demo2 {
	public static void main(String[] args) {

		List<String> input = Arrays.asList("Banglore", "chennai", "Hyderabad", "Mumbai", "Pune", "Banglore", "chennai",
				"Hyderabad", "Mumbai", "Pune");

		input.stream().limit(3).forEach(w -> System.out.println(w));
	}
}

//limit -> it prints only the first 3 elements .