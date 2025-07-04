package Control_Statement;
import java.util.*;
public class CreditSwift {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Credit score = ");
		int creditScore=sc.nextInt();
		
		System.out.println("Income = ");
		float income=sc.nextFloat();
		
		System.out.println("Debt = ");
		float debt=sc.nextFloat();
		
		System.out.println("Loan Amount Requested = ");
		float loanAmount=sc.nextFloat();
		
		
		float a=0;
		a=(debt/income)*100;
		
		if(a>40) {
			System.out.println("Loan Denied Due To High Debt");
		}
		
		if(a<=40) {
			if(creditScore>=750) {
				System.out.println("Approved");
			}else {
				System.out.println("rejected");
			}
		}
		
		if(loanAmount>(income/2)) {
			System.out.println("Denied due to high loan");
		}
		

		
	}

}
