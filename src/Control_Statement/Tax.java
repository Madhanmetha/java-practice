package Control_Statement;
import java.util.*;

public class Tax {

	public static void main(String[] args) {
		System.out.print("Enter the salary = ");
		Scanner sc=new Scanner(System.in);
		float a=sc.nextFloat();
		
		System.out.print("Dependent = ");
		int b=sc.nextInt();
		
		
		float tax=0;
		
		if(b<0||a<0) {
			System.out.println("income Cannot be negative");
		}
		
		else if(a<80000) {
			tax=a*0.1f;
		}
		
//		else if(a>80000) {
		else {
			if(b==0) {
				tax=a*0.3f;
			}
			else {
				tax=a*0.2f;
			}
			
		}

		System.out.print("Your Tax is = ");

		System.out.printf("%.2f",tax);

		
		
	}

}
