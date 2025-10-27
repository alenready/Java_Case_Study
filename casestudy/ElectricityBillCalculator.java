/**
 * Q2. Electricity Bill Calculator
Problem Statement:
Write a program to calculate the electricity bill based on the number of units
consumed.
The charges are as follows:
● For the first 100 units → ₹5 per unit
● For the next 100 units → ₹7 per unit
● Above 200 units → ₹10 per unit
Also, add a fixed charge of ₹100 to the final bill
 */
package ict.org.casestudy;
import java.util.Scanner;


public class ElectricityBillCalculator {
	
	
	
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Enter total units consumed: ");
	        int units = scanner.nextInt();
	        
	        int bill = 0;
	        
	        // Calculate bill using conditional logic
	        if (units <= 100) {
	            bill = units * 5;
	        } else if (units <= 200) {
	            bill = 500 + (units - 100) * 7; // 500 = 100*5
	        } else {
	            bill = 500 + 700 + (units - 200) * 10; // 500+700 = 100*5 + 100*7
	        }
	        
	        // Add fixed charge
	        bill += 100;
	        
	        System.out.println("Total Bill: " + bill);
	        scanner.close();
	    }
	}

	