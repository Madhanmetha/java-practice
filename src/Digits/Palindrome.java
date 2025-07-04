package Digits;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		
		if(a%10==0) {
			a=a/10;
		}
		while(a>0) {
			int b=a%10;
			System.out.print(b);
			a=a/10;
		}

	}

}
