package Digits;
import java.util.Scanner;

public class nNumbers {

	public static boolean zeroInDigit(int a) {
		while (a > 0) {
          if (a % 10 == 0) {
        	  
        	  return true;
          }
          a /= 10; 
      }
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ab= new Scanner(System.in);
		int a=ab.nextInt();
		int sum=0;
		for(int i=0;i<=a;i++) {	
			if (i % 2 == 0 && !zeroInDigit(i)) {
              System.out.print(i + " ");
          }
			sum+=i;
			
		}
		System.out.println("sum="+sum);

	}

}


