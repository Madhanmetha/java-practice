package Charecter;

import java.util.Scanner;

public class vowCount {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String a=(sc.next());
		
		int consonant=0;
		int vowel=0;
		for(int i=0; i<a.length();i++) {
			char ch=a.charAt(i);
			if(ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O') {
				vowel++;
			}else {
				consonant++;
			}
		}
		System.out.println("total vowel="+vowel);
		System.out.println("total consonant="+consonant);
	}

}
