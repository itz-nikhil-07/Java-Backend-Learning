package com.kodewala.collection2;
/*
 * author Nikhil
 * here we resolve the ambiguity of static method hiding about giving priority to the reference type.
 */
class PaymentService {
	static void process() {
	}
}

class UpiPaymentService extends PaymentService {
	static void process() {
	}
}

public class Demo1 {
	public static void main(String[] args) {
		PaymentService payment = new UpiPaymentService(); //reference type calling class method will be called
		payment.process();
	}
}