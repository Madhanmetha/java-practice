package Method;

import java.util.Scanner;

public class StudentDetails {
	
	String name;
	int mark;
	static String college="mkce";
	
	 void display() {
		System.out.println(name+mark+college);
	}
	public static void main(String[] args) {
		
		StudentDetails.college="rama";
		
		Scanner sc=new Scanner(System.in);
		StudentDetails s1=new StudentDetails();
			s1.name="m";
			s1.mark=90;
			s1.college="kncet";
			s1.display();
		

	}

}
