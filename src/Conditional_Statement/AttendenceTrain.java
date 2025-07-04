package Conditional_Statement;

import java.util.Scanner;

public class AttendenceTrain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Total number of students: ");
        int n = sc.nextInt();

        System.out.print("Number of students attended: ");
        int a = sc.nextInt();

        int[] attended = new int[a];


        for (int i = 0; i < a; i++) {
            System.out.print("Enter roll number of attended student: ");
            attended[i] = sc.nextInt();
        }

        System.out.println("\nList of Students Present:");
        for (int roll : attended) {
            System.out.println("Roll No: " + roll);
        }

        System.out.println("\nList of Students Absent:");
        for (int i = 1; i <= n; i++) { 
            boolean isPresent = false;
            for (int roll : attended) {
                if (roll == i) {
                    isPresent = true;
                    break;
                }
            }
            if (!isPresent) {
                System.out.println("Roll No: " + i);
            }
        }
    }
}
