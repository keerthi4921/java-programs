
public class Kaprekar {
    public static void main(String[] args) {
        int num = 45;
        long square = (long) num * num;

        long divisor = 10;
        int temp = num;

        while (temp >= 10) {
            divisor *= 10;
            temp /= 10;
        }

        long left = square / divisor;
        long right = square % divisor;

        if (num > 0 && left + right == num) {
            System.out.println("Kaprekar Number");
        } else {
            System.out.println("Not Kaprekar Number");
        }
    }
}
