package Array;
import java.util.*;
public class NPrime {
	
	static boolean isprime(int get) {
		if(get<=1) {
			return false;
		}else {
		for(int i=2;i<get;i++) {
			if(get%i==0)return false;
		}
		return true;
	}
		}

	public static void main(String[] args) {
		int count=0;			
		System.out.print("Enter no.of Prime number needed = ");

		Scanner sc=new Scanner(System.in);
		int total=sc.nextInt();
		
		int prime[]=new int[total];
		int number=2;
		while(count<total) {			
			if(isprime(number)) {
				prime[count]=number;
				count++;
			}
			 number++;
		}
		System.out.println(Arrays.toString(prime));
		
		

	}

}
