package search;

import java.util.Arrays;


public class FirstLastIndex {

	public static void main(String[] args) {
		int[] nums= {1,1,2,2,2,2,2,2,2,5};
		int target=2;
		
		int firstAns=check(nums, target, true);
		int lastAns=check(nums, target, false);
		
		int[] ans= {firstAns,lastAns};
		
		System.out.println(Arrays.toString(ans));
		
	}
	
	
	static int check(int[] arr,int target,boolean firstIndex) {
		
		int start=0;
		int end=arr.length-1;
		int ans=-1;
	
		
		while(start<=end) {
			int mid=start+(end-start)/2;
			
			if(arr[mid]>target) {
				end=mid-1;
			}else if(arr[mid]<target) {
				start=mid+1;
			}else {
				 ans=mid;
				if(firstIndex == true) {
					end=mid-1;
				}else{
					start=mid+1;
				}
			}
		}
		return ans;
		
	}

}
