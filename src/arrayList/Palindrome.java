package arrayList;
import java.util.*;

public class Palindrome {

	public static void main(String[] args) {

		ArrayList<Integer> arr = new ArrayList<>();
		arr.add(0);
		arr.add(1);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("how many times = ");
		int a =sc.nextInt();
		
		for(int i=2;i<a;i++) {
			arr.add(arr.get(i-2)+arr.get(i-1));
		}
		System.out.println(arr);
		
 	}

}
