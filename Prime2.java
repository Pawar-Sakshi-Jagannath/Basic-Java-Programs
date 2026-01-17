
import java.util.*;

public class Prime2 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Negative number ");
        } else if (n == 2) {

            System.out.println("2");
        } else {
            System.out.println("2");
            for (int i = 3; i <= n; i++) {
                boolean isPrime = true;
                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    System.out.println(i);
                }
            }
        }
    }
}
