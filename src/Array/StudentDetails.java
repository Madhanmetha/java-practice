package Array;
import java.util.*;

public class StudentDetails {
	
	static void age(int a) {
		Scanner sc=new Scanner(System.in);
			int age[]=new int[a];
			for(int i=0;i<a;i++) {
				System.out.print("Enter the age "+(i+1)+" = ");
				age[i]=sc.nextInt();
		}
			System.out.println(Arrays.toString(age));
	}
	
	static void name(int no,String b) {
		Scanner sc=new Scanner(System.in);
		String name[]=new String[no];
		for(int i=0;i<no;i++) {
			System.out.print("Enter the name "+(i+1)+" = ");
			name[i]=sc.next();
			
		}
		System.out.println(Arrays.toString(name));

		
	}
	
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter total number of students = ");
		StudentDetails a=new StudentDetails();
		int n=sc.nextInt();
		int no=n;
		
		a.age(n);
		
		String b= sc.nextLine();
		name(no,b);
		
	}

}
