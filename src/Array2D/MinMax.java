package Array2D;

public class MinMax {
	
	

	public static void main(String[] args) {
		int[][] arr= {
				{11,2,3},
				{12,13,14},
				{32,543,23,465}
			};
		
		int target=2;
		
		System.out.println(min(arr));
		System.out.println(max(arr));

		
		
	}

	static int min(int[][] arr) {
		
		int min=Integer.MAX_VALUE;
		
		for(int row=0;row<arr.length;row++) {
			for(int col=0;col<arr[row].length;col++) {
				if(arr[row][col]<min) {
					min=arr[row][col];
				}
			}
		} 
		
		return min;
	}
	
	
static int max(int[][] arr) {
		
		int max=Integer.MIN_VALUE;
		
		for(int row=0;row<arr.length;row++) {
			for(int col=0;col<arr[row].length;col++) {
				if(arr[row][col]>max) {
					max=arr[row][col];
				}
			}
		} 
		
		return max;
}
}
