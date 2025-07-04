package Control_Statement;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter the value = ");
		int n=sc.nextInt();
		int a=0;
		int m=n;
		while(n>0) {
			
			a=a*10+n%10;
			n/=10;
			
		}
		System.out.println("Reversed value of "+m+" is "+a);
	}

}
