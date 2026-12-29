package com.kodewala.stream3;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Driver {
	public static void main(String[] args) {
		
		List<String> input = Arrays.asList("Hyderabad","Mumbai","Banglore","Chennai","Mysore","Goa","Ahmedabad" + "Jaipur");
		
		Map<Object,List<String>> output = input.stream().collect(Collectors.groupingBy(w -> w.length()));
		
		System.out.println(output);
	}
}
 //grouping the elements by their length and using Map , however this is some new concept . 