package com.assignment.interest;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int type;
		
		System.out.println("Enter 1 for simple interest, 2 for compound interest ");
		type = scanner.nextInt();
		
		System.out.println("Enter principle amount: ");
		double principle = scanner.nextDouble();
		
		System.out.println("Enter annual interest rate: ");
		double rate = scanner.nextDouble();
		
		System.out.println("Enter duration: ");
		float duration = scanner.nextFloat();
		
		switch(type) {
			case 1: 
				SimpleInterest si = new SimpleInterest(principle, rate, duration);
				double simpleInterest = si.getSimpleInterest();
				System.out.println("Simple interest is: " + simpleInterest);
				System.out.println("End balance: " + (si.getPrinciple() + simpleInterest));
				break;
			case 2:
				CompoundInterest ci = new CompoundInterest(principle, rate, duration);
				System.out.println("Compound Interest: " + ci.getCompoundInterest());
				System.out.println("Total Amount: " + ci.getAmount());
				break;
			default:
				System.out.println("Invalid input");
		}
		scanner.close();
	}
}
	
