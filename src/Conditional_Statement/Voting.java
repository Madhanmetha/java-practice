package Conditional_Statement;
import java.util.Scanner;

public class Voting {
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.print("Your Age = ");
		int age=sc.nextInt();
		sc.nextLine();
		
		
		System.out.print("Your area = ");
		String area=sc.nextLine();
	
		System.out.print("Your're Candidate = ");
		String candidate=sc.nextLine();
		
		
		if(age>=18) {
			if(area.equals("a")) {
				System.out.println("you are in area a ");
				if(candidate.equals("sabari")) {
					System.out.println("You voted to sabari");
				}else {
					System.out.println("the candidate you choose is not in this area");
				}
			}
		
			else if(area.equals("b")) {
				System.out.println("you are in area b ");
				if(candidate.equals("rakesh")) {
					System.out.println("You voted to rakesh");
				}else {
					System.out.println("the candidate you choose is not in this area");
				}
			}
			
			else if(area.equals("c")) {
				System.out.println("you are in area c ");
				
				if(candidate.equals("madhan")) {
					System.out.println("You voted to madhan");
				}else {
					System.out.println("the candidate you choose is not in this area");
				}		
			}
			
			else {
				System.out.println("you are not in this area");
			}
			
		}else{
			System.out.println("You are not eligible because of age");
		}
	
	}

}
