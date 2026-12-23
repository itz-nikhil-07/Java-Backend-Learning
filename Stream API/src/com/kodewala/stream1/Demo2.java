package com.kodewala.stream1;
import java.util.*;
import java.util.stream.Collectors;

public class Demo2 {
	public static void main(String[] args) {
		
		List<Integer> salary = Arrays.asList(15000,25000,18000,40000,30000);
		
		//doing operations and then collecting the result as terminal operations and then printing it 
		List<Integer> result = salary.stream().filter(n -> n >= 25000).collect(Collectors.toList());
		
		System.out.println(result);
	}
}