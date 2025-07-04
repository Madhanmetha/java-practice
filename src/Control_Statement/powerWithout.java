package Control_Statement;
import java.util.Scanner;
//package Conditional_Statement;


public class powerWithout {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value for base=");
		long base=sc.nextInt();
		System.out.print("Enter the value for power=");
		long power=sc.nextInt();
		long ans=1;
		
		if(base==0) {
			System.out.println("Answer is '0' ");
			
		}else if(power==0) {
			System.out.println("1");		
			
		}else {
		
			while (power>0) {
				
				ans=ans*base;
				power--;
				
			}
		System.out.println(ans);


	}
	}
}
