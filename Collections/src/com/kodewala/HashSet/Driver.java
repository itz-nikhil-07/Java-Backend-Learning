package com.kodewala.HashSet;

import java.util.HashSet;

public class Driver {
	public static void main(String[] args) {
		
		/*
		 * default capacity = 16
		 * Load Factor = default  .75 --> 75
		 */
		HashSet<String> set = new HashSet<String>();
		
		set.add("Blr");//1st
		set.add("Blr");
		set.add("Blr");
		set.add("Blr");
		set.add("Blr");
		set.add("Blr");//6th
		
		set.add("Blr");
		set.add("Blr");
		set.add("Blr");
		set.add("Blr");
		set.add("Blr");
		set.add("Blr");//12th
		set.add("Blr");//13th
		
		
		System.out.println(set);
		
	}

}
