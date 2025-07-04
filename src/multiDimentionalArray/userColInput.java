package multiDimentionalArray;

import java.util.Scanner;


public class userColInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]=new int[3][];
				Scanner sc=new Scanner(System.in);
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=sc.nextInt();

		
		a[0]=new int[b];
		a[1]=new int[c];
		a[2]=new int[d];
		
//		FOR INPUT
		
		
		for(int row=0;row<a.length;row++) {
			for(int col=0;col<a[row].length;col++) {
				a[row][col]=sc.nextInt();
			}
		}

		
//		FOR PRINTING
		
		for(int row=0;row<a.length;row++) {
			for(int col=0;col<a[row].length;col++) {
				System.out.print(a[row][col]+" ");
			}System.out.println();
		

	}

}}
