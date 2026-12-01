import java.util.*;
public class Vowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = Character.toLowerCase(sc.next().charAt(0));
        if (ch < 'a' || ch > 'z') System.out.println("Invalid character");
        else if ("aeiou".indexOf(ch) >= 0) System.out.println("Vowel");
        else System.out.println("Consonant");
        sc.close();
    }
}