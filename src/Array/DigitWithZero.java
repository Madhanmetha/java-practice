package Array;
import java.util.*;

public class DigitWithZero {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter total anount of elements = ");
		int b=sc.nextInt();
		int a[]=new int[b];
		int count=0;
		
		
		for(int i=9;i<=b;i++) {
			int temp=i;
			boolean isZero=false;
			
			while(temp>0) {
				int rem=temp%10;
				if(rem==0) {
					isZero=true;
					break;
				}
				temp/=10;
			}

			
			if(isZero) {
				count++;
				System.out.println(i);
//				for(int j=0;j<=i;j++) {
//					a[j]=i;
//				}
//				System.out.println(a[2]);
			}
			
						
		}			
		System.out.println("total Digits containing Zero = "+count);

		
		
		
	}
}
