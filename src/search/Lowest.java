package search;

public class Lowest {

	public static void main(String[] args) {
		int[] arr = {4,5,6,7,2};
		
		int peakElement = peak(arr);
		System.out.println(peakElement);
		
	}

	private static int peak(int[] arr) {

		int start = 0;
		int end = arr.length-1;
		
		while(start < end) {
			int mid = start + (end-start)/2;
			
			if(arr[mid] > arr[mid-1] && arr[mid] > arr[mid+1] )return arr[mid];
			
			if(arr[start] >= arr[mid]) {
				end=mid;
			}else {
				start=mid;
			}
			
		}return -1;
	}
}
