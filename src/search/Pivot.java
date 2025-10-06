package search;

public class Pivot {

	public static void main(String[] args) {
				  //0,1,2,3,4,5,6,7
		int[] arr= {4,5,6,7,0,1,2,3};
		
//		24,69,100,99,79,78,67,36,26,19
		
		int target=3;
		
		int pivot=findPivot(arr);
//		System.out.print(arr[pivot]);

		
		int ans=search(arr,pivot,target);
		System.out.print(ans);
		
	}
	
	static int search(int[] arr, int pivot, int target) {

		
		if(arr[pivot]==target) {
			return pivot;
		}if(arr[0]>target) {
			return binarySearch(target, arr,pivot+1,arr.length-1);
		}
		
		return binarySearch(target,arr,0,pivot);
		
	}
	
	static int binarySearch(int target,int[] arr,int start,int end) {
		
		while(start<=end) {
			
			int mid=start+(end-start)/2;
			
			if(arr[mid]==target)return mid;
			else if(arr[mid]>target) end=mid-1;
			else start=mid+1;
		}
		
		return -1;
	}

	static int findPivot(int[] arr) {
		int start = 0;
		int end=arr.length-1;
		
		while(start<=end) {
			int mid=start+(end-start)/2;
			
			if(mid < end && arr[mid]>arr[mid+1]) return mid;
			
			if(mid > start && arr[mid-1]>arr[mid]) return mid-1;
			
			if(arr[start]<=arr[mid]) {
				start=mid+1;
			}
			else {
				end=mid;
			}
			
		}return -1;
	}
	
	
	
	

}
