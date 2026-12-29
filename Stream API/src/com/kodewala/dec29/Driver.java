package com.kodewala.dec29;

import java.util.Arrays;
import java.util.*;

public class Driver {
	public static void main(String[] args) {

		List<String> list = Arrays.asList("Raj", "Nikhil", "vivek", "anuj", "amit");

		// list.stream().map(w -> w.toLowerCase()).filter(w ->
		// w.startsWith("r")).limit(1).forEach(w -> System.out.println(w));

		Optional<String> filteredList = list.stream().map(w -> w.toLowerCase()).filter(w -> w.startsWith("r"))
				.findFirst();
		System.out.println(filteredList.get());
	}
}
//finding the first string occurring with "r" with findFirst method.