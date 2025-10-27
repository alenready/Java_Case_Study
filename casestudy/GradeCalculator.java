/**
 A program that takes marks in three subjects as input and
calculates the average and display the grade 
 */
package ict.org.casestudy;

import java.util.*;

public class GradeCalculator {
	public static void main(String[] args) {
	
	Scanner sc= new Scanner(System.in);
	int Sub1;
	int Sub2;
	int Sub3;
	
	System.out.println("Enter Marks of Sub1, Sub2, Sub3");
	 Sub1 = sc.nextInt();
	 Sub2 = sc.nextInt();
	 Sub3 =sc.nextInt();
	 int avg=(Sub1+Sub2+Sub3)/3;
	 if(avg>=90) {
		System.out.println("Print Grade A");}
		else if(avg>=80) {
			System.out.println("Print Grade B");}
		else if(avg>=70) {
			System.out.println("Print Grade C");}
		else if(avg>=60) {
			System.out.println("Print Grade D");}
		else {
			System.out.println("Print Grade F");}
		
		 	
		sc.close();
	}
}
