// 2. Armstrong number
import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int digits = String.valueOf(n).length();
        int temp = n;
        long sum = 0;
        while (temp > 0) {
            sum += (long) Math.pow(temp % 10, digits);
            temp /= 10;
        }
        System.out.println(n >= 0 && sum == n
                ? "Armstrong" : "Not Armstrong");
        sc.close();
    }
}