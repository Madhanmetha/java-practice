package Digits;
import java.util.*;
public class reverseOddEven {
	
	public static Boolean Isprime(int n) {
		   if(n<=1) {
			   System.out.println("not a prime");
			   return false;
		   }else {
			   for(int i=2;i<=n/2;i++) {
				   if(n%i==0) {
					   System.out.println("not a prime");
					   return false;
				   }
			   }
		   }
		   System.out.println("prime");
		   return true;
	   }
	
	public static void main(String[] args) {
		
		
		
		System.out.print("Enter the number = ");
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int rem=0;
		int rev=0;
		int temp=0;
		int count=0;
		while(n>0) {
			
			rem=n%10;
			rev =(rev*10)+rem;
			temp=rem;
			count++;
			
			if(count%2!=0) {
				System.out.print("oddPosition = ");
				System.out.println(rem);
				Isprime(temp);
				
								
			}else {
				System.out.print("evenPosition = ");
				System.out.println(rem);
				Isprime(temp);


			}
			
			n/=10;

		}
		System.out.println("");
		System.out.println("");
		
		System.out.println("finalReversedValue = "+rev);


		


		
		
		
	}

}
