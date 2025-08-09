package com.funtional;
interface Payment{
	void makePayment(int a);	
}
class DebitCard{
	int makePaymentbydebitcard(int x) {
		System.out.println("make payment by debit card "+x);
		return x;
	}
}

public class Method_reference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DebitCard dc=new DebitCard();
		Payment py=dc::makePaymentbydebitcard;
		py.makePayment(10);
	}

}
