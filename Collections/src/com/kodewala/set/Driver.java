package com.kodewala.set;

import java.util.HashSet;

/*
 * author Nikhil
 * Here we started with Set 
 */
public class Driver {
	public static void main(String[] args) {

		HashSet<String> city = new HashSet<String>();

		city.add("BLr");
		city.add("Ahm");
		city.add("Ahm");
		city.add("mysore");
		city.add("chennai");
		city.add("delhi");

		System.out.println(city);
	}
}