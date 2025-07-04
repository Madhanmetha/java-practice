package Digits;
import java.util.Scanner;

public class firstDigit {
	public static void main(String []args) {
	Scanner sc=new Scanner(System.in);
	int a=12345;
	int c=0;
	int b=0;
	int count=0;
	
//	Last digit
	if(a>10) {
		b=a%10;
		
	}
	
	
//	First Digit
	while(a>=10) {
		a=a/10;
		c=a;
		count++;
		while(count==2) {
			System.out.println("last second Digit = "+c);
			break;
		}

		}
		System.out.print("First Digit = ");
	System.out.println(a);
	System.out.print("Last Digit = ");
	System.out.println(b);
	System.out.println(count);
	System.out.println("c = "+c);



	}
}
