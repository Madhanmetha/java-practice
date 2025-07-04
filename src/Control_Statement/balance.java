package Control_Statement;
import java.util.*;

public class balance {

	public static void main(String[] args) {
		System.out.print("Enter current Balance = ");
		Scanner sc=new Scanner(System.in);
		float a=sc.nextFloat();
		System.out.println(" ");

		System.out.println("current Balance = "+a);
		float b=a;
//		float d=0;
		
		System.out.print("Enter purchase cost = ");
		float c=sc.nextFloat();

		if(a<0) {
			System.out.println("cannot be negative");
		}
		
		if(a<1000) {
			System.out.println("Alert!!Low Balance");
			System.out.println("Cannot make the purchase");
			System.out.println("current Balance = "+a);
		}
		else {
			System.out.println("Your purchase cost = "+c);
			a=a-c;
			System.out.println("Your new Balance = "+a);

			
			
		}
		
		

		

	}

}
