package com.kodewala.stream3;

public class Demo {
	public static void main(String[] args) {

		String input = "HelloH";
		Character firstNonRepeat = input.chars().mapToObj(c -> (char) c)
				.filter(ch -> input.indexOf(ch) == input.lastIndexOf(ch)).findFirst().orElse(null);
		System.out.println(firstNonRepeat);
	}

}
//finding the first non repeated character in the input like the answer is 'e' which is not repeated and occurs first.