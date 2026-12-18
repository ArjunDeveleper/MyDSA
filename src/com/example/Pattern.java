package com.example;

import java.util.Scanner;

public class Pattern {
	
	static void print1(int n){
		
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		 
	}
	
	static void print2(int n) {
		
		for(int i =1;i<=n;i++) {
			for(int j=1;j<=n-i+1;j++) {
				System.out.print("*");
			}
			
			System.out.println();
		}
	}
	
	
	static void print3(int n) {
		for(int i=0;i<n;i++) {
			//space
			for(int j=1;j<=n-i-1;j++) {
				System.out.print(" ");
			}
			//star
			for(int j=1;j<=i*2+1;j++) {
				System.out.print("*");
			}
			//space
			for(int j=1;j<=n-i-1;j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}
	
	static void print4(int n) {
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<i;j++) {
				System.out.print(" ");
			}
			for(int j=0;j<2*n-(2*i+1);j++) {
				System.out.print("*");
			}
			for(int j=0;j<i;j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}
	
	static void print5(int n) {
		for(int i=0;i<=2*n-1;i++) {
			int star = i;
			if(i>n) star=2*n-i;
			for(int j=1;j<=star;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	static void print6(int n) {
		int star = 1;
		for(int i=0;i<=n;i++) {
			
			
			if(i%2==0) star = 1 ;
			else star = 0;
			for(int j=0;j<=i;j++) {
						System.out.print(star);
						star = 1-star;
			}
			System.out.println();}
	}
	static void print7(int n) {
		int space = 2*(n-1);
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i);
			}
			
			for(int j=1;j<=space;j++) {
				System.out.print(" ");
			}
			
			for(int j=i;j>=1;j--) {
				System.out.print(i);
			}System.out.println();
			space -=2;
		}
	}
	
	static void print8(int n) {
		
		for(int i=0;i<=n;i++) {
			for(char c='A'; c<='A'+i;c++) {
				System.out.print(c);
			}
			System.out.println();
		}
		
	}
	
	static void print9(int n) {
		for(int i=0;i<=n;i++) {
			for(char c = 'A';c<='A'+(n-i-1);c++) {
				System.out.print(c);
			}
		System.out.println();
		}
	}
	
	static void print10(int n) {
		for(int i=0;i<=n;i++) {
			for(char c ='A';c<='A'+i;c++) {
				char d = (char)('A'+i);
				System.out.print(d);
			}
			System.out.println();
		}
	}
	
	static void print11(int n) {
		for(int i=0;i<n;i++) {
			
			
			for(int j=0;j<n-i-1;j++) {
				System.out.print(" ");
			}
			char c = 'A'; 
			int breakpoint = (2*i+1)/2;
			for(int j=1;j<=2*i+1;j++) {
				System.out.print(c);
				if(j<=breakpoint) c++;
				else c--;
			}
			
			for(int j=0;j<n-i-1;j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}
	static void print12(int n) {
		for(int i =0;i<n;i++) {
			char ch = (char)('E'-i);
			for(char c = ch; c<='E'; c++) {
				System.out.print(c);
			}
			System.out.println();
		}
	}
	static void print13(int n) {
		int intial = 0;
		for(int i=0;i<n;i++) {
			//star
			for(int j=0;j<n-i;j++) {
				System.out.print("*");
			}
			//space
			for(int j=1;j<=2*i;j++) {
				System.out.print(" ");
			}
			//star
			for(int j=0;j<n-i;j++) {
				System.out.print("*");
			}
			intial +=2;
			System.out.println();
			
		}
	intial = intial - 2;
	for(int i=0;i<n;i++) {
		//star
		for(int j=0;j<=i;j++) {
			System.out.print("*");
		}
		for(int j=0;j<intial;j++) {
			System.out.print(" ");
		}
		for(int j=0;j<=i;j++) {
			System.out.print("*");
		}
		
		System.out.println();
		intial -=2;
	}
	}
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Entern Number");
		int n = scan.nextInt();
	//	print3(n);
		print13(n);
		
		
		
		
		
	}		
}//time complexity o(n*n),space complexity(n*n)
