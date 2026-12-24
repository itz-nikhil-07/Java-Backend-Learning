package com.kodewala.stream2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.*;

public class Task {
	public static void main(String[] args) {

		List<Integer> salary = Arrays.asList(20000, 22000, 10000, 30000, 22000, 30000, 40000, 50000, 550000);

		salary.stream()
		.distinct()
		.sorted(Comparator.reverseOrder())
		.skip(1)
		.limit(1)
		.forEach(w -> System.out.println(w));
	}

}

//Finding the second highest salary as the steps are -> removing the duplicates , then sorting from high to low,
//then skipping the first element to catch the second one , then limit to 1 only so that others aren't visible, 
//then just use terminal and print the output .