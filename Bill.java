import java.util.Scanner;

public class Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int category = sc.nextInt();
        double price = sc.nextDouble();
        double discount;
        switch (category) {
            case 1: discount = 0.10; break;
            case 2: discount = 0.05; break;
            case 3: discount = 0; break;
            default:
                System.out.println("Invalid category");
                sc.close();
                return;
        }
        System.out.println("Final bill = " + price * (1 - discount));
        sc.close();
    }
}