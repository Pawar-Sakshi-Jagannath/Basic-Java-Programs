
import java.util.*;

public class DigitCount {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
        int n = sc.nextInt();
        int rem = 0, cnt = 0;
        while (n != 0) {
            rem = n % 10;
            cnt += 1;
            n = n / 10;
        }
        System.out.println("Number of digits :" + cnt);
    }
}
