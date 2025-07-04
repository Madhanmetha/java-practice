package Control_Statement;

import java.util.Scanner;

public class Factors {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int i;
		int count=2;
		System.out.print("the factors of "+a+ " =   ");
		for(i=2;i<=a/2;i++) {
			
			if(a%i==0) 
			{
				count++;
				System.out.print(i+" ");
				
				
			}
			
		}
		System.out.println(" ");
		System.out.println("the default Factors =   1 "+a);
		System.out.println("the total number of factors for "+a+ " is " +count);
	}

}
