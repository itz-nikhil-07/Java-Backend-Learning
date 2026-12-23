package com.kodewala.linkedlist;
import java.util.LinkedList;

public class Demo {
	public static void main(String[] args) {
		
		//walking through the list and debugging it to check if it works , as java is Doubly linked list so 
		//it should store data of previous node , the element , next node . 
		LinkedList<String> list = new LinkedList<String>();
		list.add("Blr");
		list.add("ch");
		list.add("mumbai");
		list.add("mysore");
		list.add("dl");
		list.add("cg");
		list.add("ahm");
		list.add("ahm");
		
		System.out.println(list);
	}
}
