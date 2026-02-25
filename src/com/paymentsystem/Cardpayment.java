package com.paymentsystem;

public class Cardpayment extends Payment {
	public Cardpayment(double amount) {
		super(amount);
	}
	@Override
	public void processPayment() {
		System.out.println("processing the cardpayment of : "+ getAmount());
	}
}
