package Digits;
import java.util.Scanner;

public class magicNumber {

	public magicNumber() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value for a = ");

		int a=sc.nextInt();
		System.out.println();

		int b=a;
		if(a<=9) {
			if(a==1) {
				System.out.println("magic number");
			}else {
				System.out.println(a);
				System.out.println("Not a magic number");

			}
		}else {
			while (a >= 10) {
	            sum = 0; 
	            while (a > 0) {
	                sum += a % 10; 
	                a /= 10; 
	                System.out.println("sum check "+sum);
	            }
				System.out.println();
	            System.out.println("next num to check Magic  number :"+sum);
	            a = sum;
	        }
			
			
			System.out.println();
			System.out.println();
			System.out.println();
			
			System.out.print("Final output: ");
			System.out.println(sum);
			
			System.out.println();
			System.out.println();

			
			if(a==1) {
				System.out.println(b+"is a Magic number");
			}else {
				System.out.println(b+"("+a+")"+" is a not Magic number");

				
			}
			
		}

	}

}
