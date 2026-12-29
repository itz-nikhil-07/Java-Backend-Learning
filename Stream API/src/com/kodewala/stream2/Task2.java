package com.kodewala.stream2;

import java.util.Arrays;
import java.util.List;

public class Task2 {
	public static void main(String[] args) {

		List<Integer> salary = Arrays.asList(20000, 25000, 30000, 15000, 20000);
		salary.stream().distinct().sorted().skip(1).limit(1).forEach(w -> System.out.println(w));
	}

}

//sorting from low to high and finding the lowest second salary