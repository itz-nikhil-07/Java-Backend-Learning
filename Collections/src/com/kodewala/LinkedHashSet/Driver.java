package com.kodewala.LinkedHashSet;

/*
 * author Nikhil
 * linked hashset is used to maintain the order as well as no duplicates.
 */
import java.util.LinkedHashSet;
import java.util.*;

public class Driver {
	public static void main(String[] args) {
		
		Set<String>set = new LinkedHashSet<>();
		
		set.add("Blr");
		set.add("ggn");
		set.add("ahm");
		set.add("mysore");
		set.add("ggn");
		set.add("rewa");
		set.add("jabalpur");
		set.add("Blr");
		
		System.out.println(set);
		
	}

}