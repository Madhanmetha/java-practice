package Method;

import java.util.Scanner;

class Prime {



	public static void main(String[] args) {
		System.out.print("enter the end value = ");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int count=0;
		
		for(int j =2;j<=num;j++) {
			if(isprime(j)) {
				System.out.print(j+" ");
				count++;

			}
			
		}
		System.out.println("");
		System.out.println("total prime numbers between 2 to "+num+" = "+count);

		
	}
	
	public static boolean isprime(int num) {
		for(int i=2;i<num;i++) {
			if(num%i ==0) return false;
		} return true;
		 
		
	}

}
