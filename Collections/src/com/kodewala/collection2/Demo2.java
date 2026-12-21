package com.kodewala.collection2;

import java.util.ArrayList;

public class Demo2 {
	public static void main(String[] args) {
		ArrayList<String> cities = new ArrayList<String>();

		cities.add("Banglore");
		cities.add("Mysore");
		cities.add("hyd");
		cities.add("ch");
		cities.add("ahm");
		cities.add("DL");
		cities.add("Mumbai");

		cities.add(3, "GGN");
		System.out.println(cities);
	}
}