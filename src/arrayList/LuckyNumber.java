package arrayList;

import java.util.*;

public class LuckyNumber {

    public static ArrayList<Integer> luckyNumbers(int[][] matrix) {
        ArrayList<Integer> arr = new ArrayList<>();
        int minCol = -1;

        for (int i = 0; i < matrix.length; i++) {
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                    minCol = j;
                }
            }

            boolean check = true;
            for (int k = 0; k < matrix.length; k++) {
                if (matrix[k][minCol] > min) {
                    check = false;
                    break;
                }
            }

            if (check)
                arr.add(min);
        }

        return arr;
    }

    public static void main(String[] args) {
        int[][] matrix = {
        		
            {3,7,8},
            {9,11,13},
            {15,16,17}
            
            };

        ArrayList<Integer> result = luckyNumbers(matrix);
        System.out.println("Lucky Numbers: " + result);
    }
}
