package com.kodewala.stream3;

import java.util.*;
import java.util.Arrays;

public class Task2 {
	public static void main(String[] args) {

		List<String> list = Arrays.asList("Blr", "bhopal", "Lucknow", "Prayagraj", "Delhi");

		list.stream().sorted((a, b) -> a.length() - b.length()).forEach(w -> System.out.println(w));
	}

}
//sorting the elements based on their character length. 