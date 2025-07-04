package Conditional_Statement;

import java.util.Scanner;
public class prime {
    public static void main(String[] args) {
    	int count=0;

        for (int num = 2; num <= 100; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                count++; 
            }
        } 
    }  

    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
