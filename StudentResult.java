
public class StudentResult {
    public static void main(String[] args) {
        int m1 = 80, m2 = 90, m3 = 70;

        int total = m1 + m2 + m3;
        double average = total / 3.0;

        char grade;

        if (average >= 90)
            grade = 'A';
        else if (average >= 75)
            grade = 'B';
        else if (average >= 50)
            grade = 'C';
        else
            grade = 'F';

        int choice = 2;

        switch (choice) {
            case 1:
                System.out.println("Total: " + total);
                break;

            case 2:
                System.out.println("Average: " + average);
                break;

            case 3:
                System.out.println("Grade: " + grade);
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}
