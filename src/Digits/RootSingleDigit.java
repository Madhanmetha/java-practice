package Digits;
import java.util.*;


public class RootSingleDigit {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value = ");
		int a=sc.nextInt();
		int b=0,ld=0;

			while(a>0||b>9) {
				
				if(a==0) {
					System.out.println("  ");
					a=b;
					b=0;
				}
				
				ld=a%10;
				b+=ld;
				a/=10;
				System.out.println(b);
			}
			
	}

}
