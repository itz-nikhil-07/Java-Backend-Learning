package com.kodewala.stream1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver {
	public static void main(String[] args) {

		// Task: find out even numbers from given list of integers and then multiply by
		// 5
		// Also you can count the number as well(total)/ print

		List<Integer> input = Arrays.asList(2, 3, 4, 6, 8, 6, 1);
		
		Stream<Integer> stream = input.stream(); //stream
		
		Stream<Integer> stream1 = input.stream();
		
		List<Integer> output = input.stream().filter(n -> n % 2 == 0).map(n -> n * 5).collect(Collectors.toList());
		System.out.println(output);
		
		//input.stream().filter(n -> n % 2 == 0).map(n -> n * 5).forEach(n -> System.out.println(n));
		
		long total = stream.filter(n -> n % 2 == 0).map(n -> n * 5).count();
		System.out.println(total);
	}
}