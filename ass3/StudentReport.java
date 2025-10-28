
package ict.org.ass3;


	
	import java.util.Scanner;

	class Student {
	    private String name;
	    private int rollNo;
	    private int[] marks = new int[5];
	    private int total;
	    private double average;
	    private String grade;

	    // Constructor
	    public Student(String name, int rollNo, int[] marks) {
	        this.name = name;
	        this.rollNo = rollNo;
	        this.marks = marks;
	    }

	    // Method to calculate total, average and grade
	    public void calculateResult() {
	        for (int mark : marks) {
	            total += mark;
	        }
	        average = total / 5.0;

	        if (average >= 90 && average <= 100) {
	            grade = "A+";
	        } else if (average >= 80) {
	            grade = "A";
	        } else if (average >= 70) {
	            grade = "B";
	        } else if (average >= 60) {
	            grade = "C";
	        } else if (average >= 50) {
	            grade = "D";
	        } else {
	            grade = "F";
	        }
	    }

	    // Method for student details and result
	    
	    public void displayReportCard() {
	        System.out.println("Student Name: " + name);
	        System.out.println("Roll Number: " + rollNo);
	        System.out.println("Total Marks: " + total);
	        System.out.println("Average: " + average);
	        System.out.println("Grade: " + grade);
	    }
	}

	public class StudentReport {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter Student Name:");
	        String name = sc.nextLine();

	        System.out.println("Enter Roll Number:");
	        int rollNo = sc.nextInt();

	        int[] marks = new int[5];

	        System.out.println("Enter marks for 5 subjects:");
	        for (int i = 0; i < 5; i++) {
	            marks[i] = sc.nextInt();
	        }

	        Student student = new Student(name, rollNo, marks);

	        student.calculateResult();
	        student.displayReportCard();

	        sc.close();
	    }
	}

	
	
	