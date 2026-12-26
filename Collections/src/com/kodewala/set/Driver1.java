package com.kodewala.set;

public class Driver1 {
	public static void main(String[] args) {

		String city = "Banglore";
		String city1 = "Banglore";
		int hash = city.hashCode();
		int hash1 = city1.hashCode();
		System.out.println(hash1);
		System.out.println(hash); // printing the unique hashCode for the variable Banglore
		// if the input of two variables are same then the hash code for both of them
		// will be equal
		
		int spreadHash = hash^(hash >>> 16); //bitwise AND operator hash & (N-1) --> 65734 & 15 --> 0 to 15 index
		int index = spreadHash & 15; //till java 7 it gives random index inspite of formula then java came up with concept of (spread S)
		System.out.println(index);
		
		Driver1 p1 = new Driver1();
		Driver1 p2 = new Driver1();
		
		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode());
		//these above both objects are different so the hashCode will be different. 
		
		
	}
}