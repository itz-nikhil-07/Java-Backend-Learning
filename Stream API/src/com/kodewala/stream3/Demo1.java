package com.kodewala.stream3;

import java.util.*;
import java.util.Arrays;

public class Demo1 {
	public static void main(String[] args) {
		
		List<Integer> nums = Arrays.asList(1,2,3,4,5,6,8);
		int result = nums.stream().filter(n -> n%2==0).mapToInt(n -> n*n).sum();
		System.out.println(result);
	}
}
//finding the even numbers then doing the square of even numbers and adding them all as result is 120.