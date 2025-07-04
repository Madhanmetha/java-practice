package Array;

public class OddIndexAdd {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4};
		int a=0;
		for(int i=0;i<=arr.length;i++) {
			if(i%2!=0) {
				a+=arr[i];
				System.out.println(a);
				
			}
		}
	}

} 



