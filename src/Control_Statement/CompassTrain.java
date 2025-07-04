package Control_Statement;
import java.util.*;

public class CompassTrain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("the compass alignment value (1 to 1000) = ");
		
		
		int a=sc.nextInt();
		if(a>1000) {
			System.out.println("Error");
		}
		
		System.out.print("number of calibration = ");
		int b=sc.nextInt();
		if(b>6) {
			System.out.println("Error");
		}
		
		
		for(int i=1;i<=b;i++) {
			System.out.print("the attempted direction value  = ");
			int c=sc.nextInt();
			if(a>c) {
				System.out.println("Still too far west!");
			}else if(a<c){
				System.out.println("Still too far east!");
			}else if(a==c) {
				System.out.println("Compass aligned! Treasure is near!");
				
			}else {
				System.out.println("ok");
			}
		}
	}

}
