package dummy;

import java.util.Arrays;

public class Check {
	
	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5};

		boolean visited;
		int steps=0;
		
		for(int i=0; i < arr.length;i++) {
//			visited =false;
			for(int j=1;j<arr.length-i;j++){
				
				if(arr[j] < arr[j-1]) {
					int t=arr[j];
					arr[j]=arr[j-1];
					arr[j-1]=t;
//					visited=true;
					steps++;
				
				}
			}
			
//			if(!visited) break;
			
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(steps);
		
	}

}
