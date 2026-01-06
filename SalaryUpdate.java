package com.index;

public class SalaryUpdate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double salary = 40000;
		
		salary += 4500;
		salary -= 1800;
		salary *= 1.1;
		salary /= 1;
		
		System.out.println("Updated Salary: " + String.format("%.2f", salary));

	}

}
