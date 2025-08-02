package arrayList;

import java.util.*;

public class Null {

	public static void main(String[] args) {
		ArrayList<Integer> list1 = new ArrayList<>();
		list1.add(1);
		list1.add(25);
		list1.add(25);

		list1.add(4);
		list1.add(null);
		list1.add(null);
		System.out.println(list1);


		list1.remove(list1.indexOf(null));
	
		
//		list1.sort(Comparator.reverseOrder());
		System.out.println(list1);

	}

}
