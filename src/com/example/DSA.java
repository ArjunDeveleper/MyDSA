package com.example;

import java.util.Scanner;

public class DSA {

	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter your value");
		int a = scan.nextInt();
		
		switch(a) {
		
		case 1:System.out.println("Monday");
		break;
		
		case 2:System.out.println("Tuesday");
		break;
		case 3:System.out.println("wednesday");
		break;
		case 4:System.out.println("thusday");
		break;
		case 5:System.out.println("Friday");
		break;
		case 6:System.out.println("Saturday");
		break;
		case 7:System.out.println("Sunday");
		break;
		default:System.out.println("no any day");
		
		} 
		
	}
	
	
}
