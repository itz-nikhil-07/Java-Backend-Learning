package com.kodewala.stream3;

import java.util.stream.Collectors;
import java.util.Map;

public class Driver1 {

	public static void main(String[] args) {
		String str = "Apple"; // perform ASCII value of each character (65,112,112,108,101)

//		str.chars().forEach(w -> System.out.println(w));
		Map<Object, Long> result = str.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(result);
	}
}
//grouping elements with new methods of stream api and counting each character if it is more than one.