package Digits;
import java.util.Scanner;

public class oddEvenCount {
	public static void main(String []args) {
		int oddCount=0;
		int evenCount=0;
		int b=0;
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		
		if(a<0) {
			a=-1*a;
		}
		while(a!=0) {
			b=a%10;
			a=a/10;
			if(b%2==0) {
				evenCount++;
			}else{
			oddCount++;
			}
		}
		System.out.println("evenCount="+evenCount);
		System.out.println("oddCount="+oddCount);
	}

}
