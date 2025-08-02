package search;

public class SplitArrayLargestSum {

	public static void main(String[] args) {
		int[] arr= {7,2,5,10,8};
		int n=2;
		
		int ans=splitArray(arr,n);
		System.out.println(ans);
	}
	
	static int splitArray(int[] arr,int n) {
		int start=0;
		int end=0;
		
		for(int i=0;i<arr.length;i++) {
			start=Math.max(start, arr[i]);
			end+=arr[i];
		}
//		System.out.println(start+"   "+end);
		
		while(start<end) {
			int mid=start+(end-start)/2;
			
			int sum=0;
			int part=1;
			
			for(int num:arr) {
				if(sum+num > mid) {
					sum=num;
					part++;
				}else {
					sum+=num;
				}
			}
			
			if(part <= n) {
				end=mid;
				
			}else {
				start=mid+1;
			}
		}
		return end;
	}

}
