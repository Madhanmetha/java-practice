package sort;

import java.util.Arrays;


// best case == O(n);
//worst case == O(n^2);

public class BubbleSort {

	public static void main(String[] args) {
		int[] arr = {11,4,1,3,1,5,7,1,99,6};
		bubbleSort(arr);
		System.out.println(Arrays.toString(arr));
	}
	
	static void bubbleSort(int[] arr) {
		boolean visited;
		
		for(int i=0; i < arr.length;i++) {
			visited =false;
			for(int j=1;j<arr.length-i;j++){
				
				if(arr[j] < arr[j-1]) {
					int t=arr[j];
					arr[j]=arr[j-1];
					arr[j-1]=t;
					visited=true;
				
					
				}
			}
			
			if(!visited) break;
			
		}
	}

}
