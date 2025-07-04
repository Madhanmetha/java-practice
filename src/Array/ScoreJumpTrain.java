package Array;

import java.util.*;

public class ScoreJumpTrain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n = sc.nextInt();


        int[] scores = new int[n];
        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
        }


        Arrays.sort(scores);


        int maxGap = 0;
        for (int i = 1; i < n; i++) {
            int gap = scores[i] - scores[i - 1];
            if (gap > maxGap) {
                maxGap = gap;
            }
        }


        System.out.println(maxGap);
    }
}
