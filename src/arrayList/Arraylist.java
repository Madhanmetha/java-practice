package arrayList;
import java.lang.reflect.Field;
import java.util.*;
import java.util.ArrayList;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Arrays;

public class Arraylist{
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(List.of(0, 1, 2, 3));
		list.remove(1); //?
		
		//System.out.println(list);
		
		
		ArrayList<String> list1 = new ArrayList<>();
		list1.add(null);
		System.out.println(list1.get(0) == null);
		//System.out.println(list1);// true?
		
		list1.sort(null);
		ArrayList<Integer> list3 = new ArrayList<>(2);
		list3.add(10);
		list3.add(20);
		list3.add(30);
		System.out.println(list3);
		
		List<String> list4 = Arrays.asList("A", "B", "C");
		//list4.add("D");
		
		ArrayList<String> list5 = new ArrayList<>(List.of("A", "B", "C"));
		for (String s9 : list5) {
//		    if (s9.equals("B")) list.remove(s);
		}
		//System.out.println(list5);
		
		ArrayList<String> a1 = new ArrayList<>(List.of("X"));
		ArrayList<String> b9 = new ArrayList<>(List.of("X"));
		System.out.println(a1 == b9);
		System.out.println(a1.equals(b9));
		
		
		ArrayList<Integer> list6 = new ArrayList<>();
		for (int i = 0; i < 10000000; i++) {
		    list6.add(i);
		}System.out.println(list6);
		
		
		ArrayList<String> list11 = new ArrayList<>(List.of("a", "b", "c", "d"));
		List<String> sub = list11.subList(1, 3);
		sub.clear();
		System.out.println(list11);
		
	}
		


	}