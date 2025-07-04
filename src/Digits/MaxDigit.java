package Digits;

import java.util.Scanner;

public class MaxDigit {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int inputDigit=sc.nextInt();
		int maxDigit=0;
//		minDigit bb = new minDigit();
//		bb.add();
		
		while(inputDigit>0) {
			int lastDigit=inputDigit%10;
			if(lastDigit>maxDigit) {
				maxDigit=lastDigit;
			}
			inputDigit=inputDigit/10;
		}
		System.out.println(maxDigit);
		
		
			}
					
	

	

}
