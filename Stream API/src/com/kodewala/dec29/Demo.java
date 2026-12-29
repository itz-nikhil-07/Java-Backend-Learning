package com.kodewala.dec29;

import java.util.Arrays;
import java.util.*;

public class Demo {
	public static void main(String[] args) {
		// finding the first element starting with "m"

		List<String> list = Arrays.asList("Mohit", "Mayank", "Naman", "Akshat", "Dhairya", "Prashant");

		boolean result = list.stream().anyMatch(w -> w.startsWith("M"));
		System.out.println(result);
	}
}
//finding any elements starting with "M". If then "true" or else "false".