package search;

public class SingleInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,1,2,2,3,3,4,8,8};
//					0,1,2,3,4,5,6,7,8
		int a=singleNonDuplicate(arr);
		System.out.println(a);
	}
	
	static int singleNonDuplicate(int[] nums) {
		int start=0;
		int end=nums.length-1;
		int mid=0;
		
		while(start<end) {
			mid=start+(end-start)/2;
			
			if(mid%2==1) {
				mid--;
			}
			if(nums[mid]==nums[mid+1]) {
				start=mid+2;
			}else {
				end=mid;
			}
			
			

		}
		
        return nums[start];
    }

}
