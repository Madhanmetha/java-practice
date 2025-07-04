package Array;
import java.util.Scanner;
public class ArrayReplace {
	public static void main(String [] args) {
		int marks[]= {1,657465,3,4,5};
		Scanner sc=new Scanner(System.in);
		
		int arr[]= new int[10];
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
			
		}
		System.arraycopy(marks, 0, arr, 0, 4);
		System.out.println(arr[1]);
	}
	
}
