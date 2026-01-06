package com.index;

import java.util.Scanner;

public class AgeValidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Age: ");
		
		int age = sc.nextInt();
		
		if (age >= 18 && age <= 60) {
			System.out.println("Valid");
		}else {
			System.out.println("Invalid");
		}
		sc.close();
	}

}
