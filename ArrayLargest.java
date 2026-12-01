
public class ArrayLargest {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int max = a[0];
        for (int n : a)
            if (n > max) max = n;
        System.out.println("Largest = " + max);
    }
}