package Conditional_Statement;
import java.util.Scanner;

public class equalWithoutArithematic {
	
	
		static void equalCheck(int a,int b) {
			
			if((a^b) == 0) {
				System.out.println("Equal");
			}else {
				System.out.println("not equal");
			}
		
		}
	public static void main(String[] args) {
		
		System.out.println("** DEFAULT INPUT PART");
		System.out.println();

		System.out.print("the Default values are ");
		
		
//		METHOD INPUT
		equalCheck(10,20);
		
		System.out.println();
		System.out.println();
		System.out.println();

		
//		USER INPUT
		System.out.println("** USER INPUT PART");
		System.out.println();

		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value 1=");
		int num1=sc.nextInt();
		System.out.print("Enter the value 2=");
		int num2=sc.nextInt();
		equalCheck(num1,num2);


		

	}

}

//Scanner sc=new Scanner(System.in);
//System.out.print("Enter the value 1=");
//int a=sc.nextInt();
//System.out.print("Enter the value 2=");
//
//int b=sc.nextInt();
//if((a^b) == 0) {
//	System.out.println("Equal");
//}else {
//	System.out.println("no");
//}