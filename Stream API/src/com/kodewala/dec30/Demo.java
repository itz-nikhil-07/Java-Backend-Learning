package com.kodewala.dec30;

import java.util.Arrays;
import java.util.*;

public class Demo {
	public static void main(String[] args) {
		//find the second non repeating character in string
		
		String name = "swiss";
		char[]arr = name.toCharArray();
		
		Character result = name.chars().mapToObj(c -> (char) c).filter(c -> name.indexOf(c) == name.lastIndexOf(c)).skip(1).findFirst().get();
		System.out.println(result);
		
	}

}
//main thread is calling the main method
//system will automatically decide like how many threads to use 