package Digits;
import java.util.Scanner;
import java.lang.Math;
public class amstrongNumber {
	public static void main(String []args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int count=0;
		int amstrong=0;
		int b=0;
		int originalnum=a;
		int reset=0;
		
		if(a<0) {
			a=-1*a;
		}
		
		while(a>0){
			b=a%10;
			count++;
			a=a/10;			
		}
		
		reset=originalnum;
		while(reset>0) {
			
			b=reset%10;
			int power=1;
			for(int i=0;i<count;i++) {
				power*=b;
			}
			amstrong+=power;
			reset/=10;
		}
		
//		reset=originalnum;
//		while(reset>0) {
//			
//			b=reset%10;
//			int power=1;
//			amstrong+=Math.pow(b, count);
//			reset/=10;
//		}

				
		if(originalnum==amstrong) {
			System.out.println(originalnum+" is amstrong");
		}else {
		
		System.out.print(originalnum+" is not a amstrong");
}}
//		System.out.println(count);	

}
