package search;

import java.util.Arrays;

public class LinearSearch {

	
	public static void main(String[] args) {
		
		int arr[][]= {
				{11,2,3},
				{12,13,14},
				{32,543,23,465}
			};
		
		int target=32;

		int[] ans=search( arr, target);
		System.out.println(Arrays.toString(ans));
	}

	 static int[] search(int arr[][], int target) {
		 
		 for(int row=0;row<arr.length;row++) {
			 for(int col=0;col<arr[row].length;col++) {
				 if(arr[row][col]==target) {
					 System.out.println(arr[row][col]);
					 return new int[]{row,col};
			 }
			 
		 }
	}
		 return new int[]{-1,-1};

}
	 
}
