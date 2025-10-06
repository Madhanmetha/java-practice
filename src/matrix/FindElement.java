package matrix;

import java.util.Arrays;

public class FindElement {

	public static void main(String[] args) {
		int[][] matrix = {
				{1,2,3,4,5},
				{6,7,8,9,10},
				{11,12,13,14,15}
				};
		
		int target = 122;
		
		System.out.println((findRange(matrix,target)));
	}

//	 static int[] findRange(int[][] matrix, int target) {
	
	 static boolean findRange(int[][] matrix, int target) {
		 int rows = matrix.length;
		 int cols = matrix[0].length;
		 
		 
		 int rStart=0;
		 int rEnd=rows-1;
		 
		 for(int row=0;row<rows;row++) {
			 if(matrix[row][0] <= target && matrix[row][cols-1] >= target ) {
				 boolean ans=find(row,matrix,target);
				 return ans;
			 }
		 }
		 
		return false;
	}

	  static boolean find(int row, int[][] matrix, int target) {

		  int start=0;
		  int end=matrix[row].length-1;
		  
		  while(start<=end) {
			  int mid=start+(end-start)/2;
			  
			  if(matrix[row][mid]==target) return true;
			  
			  else if(matrix[row][mid]>target) end=mid-1;
			  
			  else start=mid+1;
		  }
		  
		  
		  return false;
	 }

	  

	 

}
