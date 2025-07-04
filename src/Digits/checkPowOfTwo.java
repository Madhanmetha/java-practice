package Digits;

import java.util.Scanner;

public class checkPowOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int a = sc.nextInt();

        if(a>0) {
        if ((a & (a - 1)) == 0) {
            System.out.println(a + " is a power of 2.");
        } else {
            System.out.println(a + " is not a power of 2.");
        }

        sc.close(); 
    }
}}
