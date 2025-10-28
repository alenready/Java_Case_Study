
package ict.org.assesment;

	
	
	import java.util.Scanner;

	// Class - customer details and bill calculation
	class ElectricityBill {
	    private String customerName;
	    private int customerId;
	    private int units;
	    private double totalBill;

	    
	    public ElectricityBill(String customerName, int customerId, int units) {
	        this.customerName = customerName;
	        this.customerId = customerId;
	        this.units = units;
	    }

	    
	    public void calculateBill() {
	        if (units <= 100) {
	            totalBill = units * 5;
	        } else if (units <= 300) {
	            totalBill = (100 * 5) + ((units - 100) * 7);
	        } else {
	            totalBill = (100 * 5) + (200 * 7) + ((units - 300) * 10);
	        }

	        // for 5% discount
	        if (totalBill > 2000) {
	            totalBill = totalBill - (totalBill * 0.05);
	        }
	    }

	   
	    public void displayBill() {
	        System.out.println("Customer Name: " + customerName);
	        System.out.println("Customer ID: " + customerId);
	        System.out.println("Units Consumed: " + units);
	        System.out.println("Total Bill: ₹" + totalBill);
	    }
	}

	// StudentReport class
	public class Main {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter Customer Name:");
	        String name = sc.nextLine();

	        System.out.println("Enter Customer ID:");
	        int id = sc.nextInt();

	        System.out.println("Enter Units Consumed:");
	        int units = sc.nextInt();

	        // Object creation
	        ElectricityBill bill = new ElectricityBill(name, id, units);

	        bill.calculateBill();
	        bill.displayBill();

	        sc.close();
	    }
	}

