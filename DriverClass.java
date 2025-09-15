package com.mycompany.csc229_211review_lab02hw;

import java.util.Scanner;

public class DriverClass {

	public static void main(String[] args) {
		// Create a new Student object
		Student std1 = new Student("James", (short)20);

		// Scanner to take user input
		Scanner input = new Scanner(System.in);

		// Prompt for GPA
		System.out.print("Enter GPA for " + std1.getName() + ": ");
		double gpa = input.nextDouble();
		std1.setGpa(gpa);

		// Prompt for Address
		input.nextLine(); // consume leftover newline
		System.out.print("Enter Address for " + std1.getName() + ": ");
		String address = input.nextLine();
		std1.setAddress(address);

		// Print student details
		System.out.println(std1);

		// Close scanner
		input.close();
	}
}
