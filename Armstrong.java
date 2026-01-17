
import java.util.*;

public class Armstrong {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = sc.nextInt();
        int org = n;
        int rem = 0;
        int total = 0;
        while (n != 0) {
            rem = n % 10;
            total = total + rem * rem * rem;
            n = n / 10;
        }
        System.out.println("Total :" + total);
        if (org == total) {
            System.out.println("Number is armstrong");
        } else {
            System.out.println("Number is not armstrong");
        }
    }
}
