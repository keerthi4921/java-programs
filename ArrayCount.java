
public class ArrayCount {
    public static void main(String[] args) {
        int[] a = {10, 15, 20, 25, 30};
        int even = 0, odd = 0;
        for (int n : a) {
            if (n % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Even = " + even);
        System.out.println("Odd = " + odd);
    }
}