package Digits;
import java.util.*;

public class DigitRemoval {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value = ");
		int a=sc.nextInt();
		System.out.print("Enter 'e' or 'o' = ");

        char b = sc.next().charAt(0);
        
        int rem =0 , rev = 0 , temp=0;
        int op=0;
        
        int rem1 =0 , rev1 = 0 ;

		
//		if(a<9) {
//			System.out.println(a);
//		}
		
		if(b=='e'||b=='E') {
			while(a>0) {
				rem=a%10;
				if(rem%2!=0) {
					rev=rev*10+rem;
				}
				a/=10;
			}
			temp=rev;
			
			while(temp>0) {
				rem1=temp%10;
				rev1=rev1*10+rem1;
				temp/=10;
			}
			
			System.out.println(rev1);

		}
		
		else if(b=='o'||b=='O') {
			while(a>0) {
				rem=a%10;
				if(rem%2==0) {
					rev=rev*10+rem;
				}
				a/=10;
			}
			temp=rev;
			
			while(temp>0) {
				rem1=temp%10;
				rev1=rev1*10+rem1;
				temp/=10;
			}
			
			System.out.println(rev1);

		}
		else {
			System.out.println("enter only 'o' or 'O' or 'e' or 'E' !!!");
		}

	}

}
