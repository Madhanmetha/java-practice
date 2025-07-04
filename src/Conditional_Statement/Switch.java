package Conditional_Statement;

import java.util.Scanner;

public class Switch {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		
		switch(a) {
		case 1:{
			System.out.println("1");
		}
		case 2:{
			System.out.println("2");
		}
		case 3:{
			System.out.println("3");
		}
		default:{
			System.out.println("Enter proper input");
		}
		}
	}

}
