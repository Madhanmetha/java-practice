package exeception;

public class Prime {

    public static void main(String[] args) {
        System.out.println("Prime numbers from 0 to 100:");

        for (int i = 0; i <= 100; i++) {
            boolean isPrime = true;

            if (i == 0 || i == 1) {
                System.out.println(i + " is not a prime number");
                continue;
            }

            for (int j = 2; j <= i / 2; j++) {  // ✅ use i/2 instead of sqrt(i)
                try {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                } catch (Exception e) {
                    System.out.println("Error while checking " + i + " with " + j);
                }
            }

            if (isPrime) {
                System.out.println(i + " is a prime number");
            }
        }
    }
}
