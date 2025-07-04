package Control_Statement;
import java.util.*;

public class AutoCalc {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the day = ");
		int a=sc.nextInt();
		int b=0;
		int c=a-3;
		int d=a-7;
		if(a>0&&a<4) {
			b=500*a;
			System.out.println("the rent for "+a+" days = "+b);
			
			
		}
		
		else if(a>3&&a<8) {
			
			b=(500*3)+(400*c);
			System.out.println("the rent for "+a+" days = "+b);
		}
		
		else{
			b=(3*500)+(400*4)+(300*d);
			System.out.println("the rent for "+a+" days = "+b);
		}
		
	}

}
