package exeception;

public class ZeroDivision {
	public static void main(String[] args) {
		try {
			
		int a=11000;
		System.out.println(a/0);
		int arr[]= {1,2,3,4};
		System.out.println(arr[10]);
		//Even though it is exception, it only check for zero division exception.
		//it will directly send to the catch block
		
		}catch (Exception e) {
			System.out.println(e);
		}
		
	}

}
