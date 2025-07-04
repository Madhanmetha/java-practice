package exeception;
import java.util.*;

public class InputMissMatchException {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value = ");
		try {
			int num=sc.nextInt();
			System.out.println("value = "+num);
			
		} catch (Exception e) {
			System.out.println(e);

		}
		
		
		
	}

}
