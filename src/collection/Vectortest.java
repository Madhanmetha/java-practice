package collection;
import java.util.*;

public class Vectortest {

	public static void main(String[] args) {
		Vector <Integer> l=new Vector <Integer>();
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
		System.out.println();
		System.out.println(l.capacity());

		
		
	}

}
