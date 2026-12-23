package com.kodewala.stream1;
import java.util.*;
import java.util.Arrays;

public class Demo3 {
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1,3,4,2,5);
		
		//the idea here is that we are multiplying each number by 2 and printing it using terminal operations 
		numbers.stream().map(n -> n * 2).forEach(n -> System.out.println(n));
	}
}
