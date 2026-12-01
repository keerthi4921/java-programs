
import java.util.Scanner;
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long temp = Math.abs((long) n), reverse = 0;
        while (temp > 0) {
            reverse = reverse *  10 + temp % 10;
            temp /= 10;
        }
        System.out.println(n < 0 ? -reverse : reverse);
        sc.close();
    }
}