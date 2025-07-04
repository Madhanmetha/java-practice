package switchCase;
import java.util.Scanner;

public class Calculator {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value for A = ");
		int A=sc.nextInt();
		System.out.print("Enter the value for B = ");
		int B=sc.nextInt();
		System.out.print("Enter the value for C = ");
		char C=sc.next().charAt(0);
		
		switch (C) { 
		
		default:
			System.out.println("invalid cases");
			break;
		
		case '+':
			System.out.println(A+B);
			break;
			
		case '-':
			System.out.println(A-B);
			break;
			
		case '*':
			System.out.println(A*B);
			break;
			
		case '/':
			System.out.println(A/B);
			break;

		


		
		

		}

	}
}
