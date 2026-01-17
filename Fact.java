
import java.util.*;

public class Fact {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter A Number :");
        int num = sc.nextInt();
        int calc = 1;
        for (int i = 1; i <= num; i++) {
            calc *= i;
        }
        System.out.println("Factorial :" + calc);
    }
}
