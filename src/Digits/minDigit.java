package Digits;

import java.util.Scanner;

public class minDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int minDigit=9;
		int lastDigit=0;
		while(a>0) {
			lastDigit=a%10;
			if(lastDigit<minDigit) {
				minDigit=lastDigit;
			}
			a=a/10;
			
		
	}System.out.println(minDigit);

	}
	
//	void add()
//	{
//	}
//	}
}
