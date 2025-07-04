package Digits;
import java.util.*;

public class FirstLastDigitSwap {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Number = ");
		int a=sc.nextInt();
		
		int fd=0,ld=0;
		
		int temp=0;
		int rem=0,rev=0;
		int rem1=0,rev1=0;
		int count=0;
		
		
		ld=a%10;
		while(a>0) {
			rem=a%10;
			rev=rev*10+rem;
			a/=10;
			count++;

		}		
		
		temp=rev;
		fd=temp%10;
		
		
		temp/=10;
		while(temp>=9) {
			rem1=temp%10;
			rev1=rev1*10+rem1;
			temp/=10;
		}
				
		System.out.print(ld);
		System.out.print(rev1);
		System.out.print(fd);

	}

}
