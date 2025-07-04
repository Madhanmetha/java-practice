package Array;
import java.util.*;


public class StudentMarkTrainTask {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		int temp=0;
		for(int i=0;i<n;i++) {
			System.out.println("Enter your mark = ");
			arr[i]=sc.nextInt();
		}
		int max=arr[0],min=arr[0];
		float avg=0;
		
		
		
		for(int i:arr) {
//			System.out.println(i);
			if(min>i) {
				min=i;
			}else if (max<i) {
				max=i;
			}
			avg+=i;
			
		}
		System.out.println("max = "+max);
		System.out.println("min = "+min);
		System.out.println("avg = "+(avg/n));


		
		

	}

}
