package Array;
import java.util.*;

public class SampleArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
//		int[] regNumber = new int[10];
		int regNumber[]= new int[10];
		regNumber[0]=1001;
		for(int j=0;j<5;j++) {
			regNumber[j]=1000*(j+1)+1;

		}
		
		for(int i=5;i<regNumber.length;i++) {				
				regNumber[i]=sc.nextInt();
			
		}
		for(int i:regNumber) {
			System.out.println(i);

		}		
		System.out.println(args);

		
		
	}
	

}
