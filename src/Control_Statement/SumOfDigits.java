package Control_Statement;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int count=0;
		int digit=0;
		while(a>0) {
			digit=a%10;
			count+=digit;
			a=a/10;
				

	}
		System.out.println(count);

}
}