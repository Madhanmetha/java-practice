package exeception;
import java.io.*;

public class PriorityCheck {

	public static void main(String[] args) {
        try {
            int a = 10 / 0; // Unchecked Exception (Arithmetic)
            FileReader fr = new FileReader("data.txt"); // Checked Exception
            fr.read();

        } catch (IOException e) {
            System.out.println(e);
        } 
    }
}
