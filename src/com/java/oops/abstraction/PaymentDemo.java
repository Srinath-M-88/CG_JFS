package com.java.oops.abstraction;
interface UPI{
	
	public void gpay(int amt);
}

public class PaymentDemo implements UPI {
	@Override
	public void gpay(int amt) {
		System.out.println("");
	}
 

}
