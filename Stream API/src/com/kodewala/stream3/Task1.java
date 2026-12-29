package com.kodewala.stream3;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Task1 {
	public static void main(String[] args) {

		List<String> cities = Arrays.asList("Blr", "chn", "Blr", "chn", "Hyderabad", "mysore");

		Set<String> set = new HashSet<>();
		List<String> duplicates = cities.stream().filter(city -> !set.add(city)).collect(Collectors.toList());
		System.out.println(duplicates);
	}
} //printing the duplicate variables not ignoring them just calling them out.