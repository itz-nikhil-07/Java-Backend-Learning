package com.kodewala.dec29;

public class Driver1 {
	public static void main(String[] args) {
		String name = "swiss";
		char arr[] = name.toCharArray();

//		for(int index = 0; index < arr.length; index++) {
//			if(name.indexOf(arr[index]) == name .lastIndexOf(arr[index])) {
//				System.out.println(arr[index]);
//				break;

		Character output = name.chars().mapToObj(c -> (char) c).filter(c -> name.indexOf(c) == name.lastIndexOf(c))
				.findFirst().get();
		System.out.println(output);
	}
}
//finding the first non repeating character of element "swiss".