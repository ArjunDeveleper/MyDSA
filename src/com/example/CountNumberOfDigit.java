package com.example;

public class CountNumberOfDigit {

	
	public static void main(String[] args) {
		
		int n = 1234;
		
		int count =0;
		
		while(n>0) {
			
			count++;
			int lastDigit = n%10;
		n=	n/10;
			System.out.println(lastDigit+" "+n);
		}
		System.out.println(count+" "+n);
		
	}
	
	
}
