package search;

public class BitonicMax {

	public static void main(String[] args) {

		int[] arr= {24,69,100,199,79,78,67,36,26,19};

		int a=findPivot(arr);
		System.out.println(a);
	}

	 static int findPivot(int[] arr) {
		 int start=0;
		 int end=arr.length-1;
		 int mid=0;
		 
		 while(start<end) {
			 mid=start+(end-start)/2;
			 
			 if(arr[mid]>arr[mid+1]) {
				 end=mid;
				 
			 }else start= mid+1;
		 }return start;
		 
		 
	}

}
