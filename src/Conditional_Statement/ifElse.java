package Conditional_Statement;
import java.util.Scanner;

public class ifElse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int mark=sc.nextInt();
		if(mark>60 & mark<=100){
			System.out.println("excellent");
		}
		else if(mark>40 & mark<59){
			System.out.println("good");
			
		}
		else if(mark>0 & mark<39) {
			System.out.println("poor");
		}
		else {
			System.out.println("Error:Give proper input");
		}

	}
}

