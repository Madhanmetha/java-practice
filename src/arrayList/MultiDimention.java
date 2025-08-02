package arrayList;

import java.util.*;

public class MultiDimention {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<ArrayList<Integer>> list=new ArrayList<>();
		
		
		for(int i=0; i<3;i++) {
			System.out.print("i = ");
			list.add(new ArrayList<>());
			
			for(int j=0;j<2;j++) {
				list.get(i).add(sc.nextInt());
			}
		}
		System.out.println(list);
	}

}
