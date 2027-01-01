package com.kodewala.TreeSet;
/*
 * author Nikhil
 * TreeSet maintain the uniqueness and also at the same time it maintains the sorting order of set which is ascending order.
 */
import java.util.*;
import java.util.TreeSet;

public class Driver {
	public static void main(String[] args) {

		Set<String> set = new TreeSet<String>();

		set.add("blr");
		set.add("ggn");
		set.add("ahm");
		set.add("mysore");
		set.add("ggn");
		set.add("rewa");
		set.add("jabalpur");
		set.add("blr");
		
		System.out.println(set);
	}
}