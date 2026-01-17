
import java.util.*;

public class NumPow {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Base :");
        int base = sc.nextInt();
        System.out.println("Enter Power :");
        int pow = sc.nextInt();
        long c = 1;
        for (int i = 1; i <= pow; i++) {
            c *= base;
        }
        System.out.println(c);
    }
}
