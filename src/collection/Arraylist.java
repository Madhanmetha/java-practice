package collection;
import java.util.*;

public class Arraylist {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList <Integer>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		
		l.set(2, 300);
		
		l.remove(4);
		
		l.addFirst(1000);
		
		l.addLast(5000);
		
		l.sort(null);
		
		for(int i:l) {
			System.out.println(i);
		}
		System.out.println(l);

		
		
	}

}
