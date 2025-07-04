package arrayList;
import java.util.*;

public class Basic {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=5;
		
		ArrayList<Integer> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			list.add(sc.nextInt());
		}
		System.out.println(list);
		
//		to change the value using the index
		
		list.set(2, 99);
		
		System.out.println(list);
		
//		to print using the loop
		
		for(int i=0;i<n;i++) {
			System.out.print(list.get(i)+"  ");
		}

	}
}
