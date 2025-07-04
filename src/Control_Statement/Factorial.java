package Control_Statement;

import java.util.Scanner;

class Factorial {


	public static void main(String[] args) {
		
 		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number for factorial = ");
		int num=sc.nextInt();
		int a=1;
		
		if(num==0) {
			System.out.println(" the factorial of 0 = 1");
		}else {
			
		for(int i=1;i<=num;i++) {
			 a*=i;
		}
		 System.out.println("the factorial of "+num+" is " +a);

		
	}

}
}