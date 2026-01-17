
import java.util.*;

public class Fibo {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter A Number :");
        int num = sc.nextInt();
        if (num < 0) {
            System.out.println("Negative number ");
        } else {
            System.out.println("0");
            System.out.println("1");
            System.out.println(calcFibo(num));
        }
    }
}
