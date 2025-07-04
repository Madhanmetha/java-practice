package Control_Statement;

import java.util.Scanner;

public class While {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int count=0;
		while(a>0){
//			a = a / 10;
//			count++;
			count=a%10;
			System.out.print(count);
			a=a/10;

		}
//		System.out.print(count);
	}

}
