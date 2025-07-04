package Control_Statement;
import java.util.*;

public class BikerTrain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("total = ");
		int n=sc.nextInt();
		int count=0;
		int arr[]=new int[n];
		
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			
		}
		for(int i:arr) {
			if(i<0) {
				count++;
			}
			
		}
		System.out.println("total = "+count);
	}

}
