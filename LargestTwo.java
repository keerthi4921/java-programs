import java.util.*;
public class LargestTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        System.out.println("Largest = " + Math.max(a, b));
        sc.close();
    }
}