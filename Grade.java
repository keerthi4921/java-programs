import java.util.*;
public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        if (m < 0 || m > 100) System.out.println("Invalid marks");
        else if (m >= 90) System.out.println("A");
        else if (m >= 75) System.out.println("B");
        else if (m >= 60) System.out.println("C");
        else if (m >= 35) System.out.println("D");
        else System.out.println("Fail");
        sc.close();
    }
}