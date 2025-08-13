package search;

public class FindMinimuminRotatedSortedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {10,2,6,7,8,9,2};
		int ans=pivot(nums);
		System.out.println(ans);
		System.out.println(nums[ans+1]);
//		
	}
	
	static int pivot(int[] nums){
        int start=0;
        int end=nums.length-1;
        int mid=0;

        while(start <= end){
            mid=start + (end-start)/2;

            if(mid < end && nums[mid] > nums[mid+1]) return mid;

            if(mid > start && nums[mid] < nums[mid-1]) return mid-1;

            
            
            if(nums[start] == nums[mid] && nums[mid] == nums[end]) {
            	
            	if(start < end && nums[start] > nums[start+1]) return start;
            	start++;
            	
            	if(end > start && nums[end] < nums[end-1]) return end-1  ;
            	end--;
            }else if(nums[start] > nums[mid]) end = mid-1;
            else start = mid+1;
            

        }return -1;
    }
}
