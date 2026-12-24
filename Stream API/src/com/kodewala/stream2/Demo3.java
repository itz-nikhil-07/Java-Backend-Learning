package com.kodewala.stream2;

import java.util.Arrays;
import java.util.List;

public class Demo3 {
	public static void main(String[] args) {

		List<String> input = Arrays.asList("Banglore", "chennai", "Hyderabad", "Mumbai");

		input.stream().skip(2).forEach(w -> System.out.println(w));
	}
}
//skip -> it skips the first 2 elements 