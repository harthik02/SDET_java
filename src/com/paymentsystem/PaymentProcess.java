package com.paymentsystem;
import java.util.Scanner;

	public class PaymentProcess {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter amount: ");
	        double amount = sc.nextDouble();

	        System.out.println("Choose Payment Method:");
	        System.out.println("1. Card");
	        System.out.println("2. UPI");

	        int choice = sc.nextInt();

	        // 🔹 Lambda-based validator
	        PaymentValidator validator = amt -> amt > 0;

	        if (!validator.validate(amount)) {
	            System.out.println("Invalid payment amount!");
	            sc.close();
	            return;
	        }

	        // 🔹 Runtime Polymorphism
	        Payment payment;

	        if (choice == 1) {
	            payment = new Cardpayment(amount);
	        } else {
	            payment = new UPIPayment(amount);
	        }

	        payment.processPayment(); // Polymorphic call

	        sc.close();
	    }
	}


