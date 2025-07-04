package Conditional_Statement;

public class sirQuestion {
    public static void main(String[] args) {
        int x = 9;
        int y = 6;
        
        for (int z = 0; z < 6; z++, y--) {
            if (x > 2) {
                x--;
                label:
                while (x > 5) {
                    System.out.print(x + " ");
                    --x;
                    continue label;
                }
                x--;
            }
        }
    }
}
