package Array;

import java.util.*;

public class Sort {

	public static void main(String[] args) {
		int arr []= {10,2,4,3,12,22};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
			
		}
		System.out.println(Arrays.toString(arr));
		
		

		
		
	}

}

//		Arrays.sort(arr);
//		System.out.println(arr);
//		System.out.println(arr.toString());
//		System.out.println(Arrays.toString(arr));
//
//
//		
//		int arr2[]=new int [5];
//		Arrays.fill(arr2, 12);
//		System.out.println(arr2.toString());
//		System.out.println(Arrays.toString(arr2));
//		
//		
//		arr2=Arrays.copyOf(arr, 2);
//		System.out.println(Arrays.toString(arr2));