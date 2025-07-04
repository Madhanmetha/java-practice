package Array;
import java.util.*;

public class EvenNumber {
	
	static boolean isEven(int i) {
		if(i%2==0) {
			return true;
		}
		return false;
	}
	
	static void display(int k[]) {
		
		for(int i:k) {
			System.out.print(i+" ,");
		}
		System.out.print("]");
	}
	
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int arr[]=new int[a/2];
		int index=0;
		
		for(int i=1;i<=a;i++) {
			if(isEven(i)) {
				arr[index]=i;
				index++;
		}
		
		}
		//System.out.println(Arrays.toString(arr));
		System.out.print("[");
		
			display(arr);
			}

}
