package Array;
import java.util.*;

public class EmployeeTrain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n1 = sc.nextInt();
        int[] empA = new int[n1];
        for (int i = 0; i < n1; i++) {
            empA[i] = sc.nextInt();
        }

        int n2 = sc.nextInt();
        int[] empB = new int[n2];
        for (int i = 0; i < n2; i++) {
            empB[i] = sc.nextInt();
        }


        ArrayList<Integer> common = new ArrayList<>();
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                if (empA[i] == empB[j] && !common.contains(empA[i])) {
                    common.add(empA[i]);
                }
            }
        }

        if (common.isEmpty()) {
            System.out.println("None");
            System.out.println(0);
        } else {
            Collections.sort(common);
            for (int id : common) {
                System.out.print(id + " ");
            }
            System.out.println();
            System.out.println(common.size());
        }
    }
}
