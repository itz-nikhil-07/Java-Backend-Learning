package com.kodewala.stream2;

import java.util.Arrays;
import java.util.List;

public class Demo1 {
	public static void main(String[] args) {
		
		List<String> input = Arrays.asList("Banglore","chennai","Hyderabad","Mumbai","Pune","Banglore","chennai","Hyderabad","Mumbai","Pune");
		
		input.stream().distinct().forEach(w -> System.out.println(w));
	}
}
//distinct -> it removes the duplicate