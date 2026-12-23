package com.kodewala.stream1;
import java.util.ArrayList;
import java.util.*;

public class Demo1 {
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(10,20,15,25,30,35);
		
		//below we converting list into stream and then filter it out (Intermediate) then applying forEach (Terminal)
		//to end up stream . 
		numbers.stream().filter(n -> n > 20).forEach(n -> System.out.println(n));
	}
}
