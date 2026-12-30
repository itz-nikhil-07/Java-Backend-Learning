package com.kodewala.dec30;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.*;
import java.util.Map;

public class Driver {
	public static void main(String[] args) {

		List<String> cities = Arrays.asList("Delhi", "Mumbai", "Bengaluru", "Hyderabad", "Chennai", "Kolkata", "Pune",
				"Ahmedabad", "Jaipur", "Lucknow", "Bhopal", "Indore", "Rewa", "Patna", "Ranchi", "Chandigarh", "Surat",
				"Nagpur", "Varanasi", "Kochi");

		Map<Boolean, List<String>> result = cities.stream().collect(Collectors.partitioningBy(w -> w.startsWith("R")));
		System.out.println(result);

	}
}
//partiniong the elements on basis of "R" and rest all elements.
//datatype of partiniong by will be map.