
public class ArraySmallest {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int min = a[0];
        for (int n : a)
            if (n < min) min = n;
        System.out.println("Smallest = " + min);
    }
}