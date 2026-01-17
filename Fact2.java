
import java.util.*;

public class Fact2 {

    static public long fact(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * (fact(n - 1));
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter A Number :");
        int num = sc.nextInt();
        long f = fact(num);
        System.out.println("Fcatorial :" + f);
    }
}
