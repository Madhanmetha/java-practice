package String;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
//		String s1="silent";
//		String s2="listen";
		
		
		String s1="abab";
		String s2="aabb";
		 
		
		char arr1[]=s1.toCharArray();
		char arr2[]=s2.toCharArray();
		boolean visited[]=new boolean[arr2.length];
		int count=0;

		
		if(s1.length()==s2.length()) {
			if(s1.equals(s2)) {
				System.out.println("its Anagram");
			}
			
			for(int i=0;i<s1.length();i++) {
				for(int j=0;j<s2.length();j++) {
					if((arr1[i]== arr2[j]) && !visited[j]) {
						visited[j]=true;
						count++;
						break;
					}
				}
			}
			if(count==s1.length()) {
				System.out.println("its Anagram");
			}else {
				System.out.println("no");
			}
		}else {
			System.out.println("no");
		}
		
		System.out.println(Arrays.toString(visited));
		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));

	}

}
