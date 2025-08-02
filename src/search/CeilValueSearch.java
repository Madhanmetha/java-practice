package search;
import java.util.*;

public class CeilValueSearch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Total Elements in the Array = ");
		int n=sc.nextInt();

		
		int[] arr=getValues(sc,n,"Array1");
		
		System.out.print("Target value to Search = ");
		int target=sc.nextInt();

		int a=aBinarySearch(arr,target);
		System.out.println("The Targer value is at the index = "+a);

	}

	 static int aBinarySearch(int[] arr, int target) {
		 int start=0;
		 int end=arr.length-1;
		 
		 while(start<=end) {
			 int mid=(start+end)/2;
			 
			 if(arr[mid] == target) return mid;
			 else if(arr[mid]>target) {
				 end=mid-1;
			 }
			 else {
				 start=mid+1;
			 }
		 }
		 
		 return end;
	}

	 static int[] getValues(Scanner sc, int n, String name) {
		 int[] arr=new int[n];
		 System.out.print("Enter the array elements = ");
		 for(int i=0;i<n;i++) {
			 arr[i]=sc.nextInt();
		 }
		 return arr;
	}

}
