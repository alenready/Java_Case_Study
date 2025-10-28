
package ict.org.assesment;

import java.util.Scanner;
//public class StudentReport {

	
	
	class Student {
	    private String name;
	    private int roll;
	    private int[] marks;

	    public Student(String name, int roll, int[] marks) {
	        this.name = name;
	        this.roll = roll;
	        this.marks = marks;
	    }

	    public int getTotal() {
	        int total = 0;
	        for (int m : marks) {
	            total += m;
	        }
	        return total;
	    }

	    public double getAverage() {
	        return getTotal() / 5.0;
	    }

	    public String getGrade() {
	        double avg = getAverage();
	        if (avg >= 90) return "A+";
	        else if (avg >= 80) return "A";
	        else if (avg >= 70) return "B";
	        else if (avg >= 60) return "C";
	        else if (avg >= 50) return "D";
	        else return "F";
	    }

	    public void display() {
	        System.out.println("Student Name: " + name);
	        System.out.println("Roll Number: " + roll);
	        System.out.println("Total Marks: " + getTotal());
	        System.out.println("Average Marks: " + getAverage());
	        System.out.println("Grade: " + getGrade());
	    }
	}

	public class StudentReport {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String name = sc.nextLine();
	        int roll = sc.nextInt();

	        int[] marks = new int[5];
	        for (int i = 0; i < 5; i++) {
	            marks[i] = sc.nextInt();
	        }

	        Student s = new Student(name, roll, marks);
	        s.display();

	        sc.close();
	    }
	}
	}
	
	