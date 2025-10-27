/**
 * 
 */
package ict.org.casestudy;

import java.util.Scanner;
public class DiscountCalculator {
	
	

		    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Enter purchase amount: ");
	        double amount = scanner.nextDouble();
	        
	        double finalPrice;
	        
	        //  discount rules 
	        if (amount > 5000) {
	            finalPrice = amount * 0.80;  // 20% 
	        } else if (amount > 2000) {
	            finalPrice = amount * 0.90;  // 10% 
	        } else {
	            finalPrice = amount;         // No discount
	        }
	        
	        // Display result with 2 decimal places
	        System.out.printf("Final Price: %.2f%n", finalPrice);
	        scanner.close();
	    }
	}

