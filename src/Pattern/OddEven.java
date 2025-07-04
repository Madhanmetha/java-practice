package Pattern;
import java.util.Scanner;

public class OddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int N = sc.nextInt();

        for (int i = 1; i <= N; i++) {
            int count = 0; 
            int num = (i % 2 == 0) ? 2 : 1;
            while (count < i) {
                System.out.print(num + " ");
                num += 2; 
                count++;
            }

            System.out.println(); 
            }
    }
}
