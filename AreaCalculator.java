
public class AreaCalculator {
    public static void main(String[] args) {
        int choice = 2;
        double area;

        switch (choice) {
            case 1:
                int side = 5;
                area = side * side;
                System.out.println("Square Area: " + area);
                break;

            case 2:
                double radius = 7;
                area = 3.14 * radius * radius;
                System.out.println("Circle Area: " + area);
                break;

            case 3:
                int length = 10, breadth = 5;
                area = length * breadth;
                System.out.println("Rectangle Area: " + area);
                break;

            case 4:
                double a = 6, b = 8, height = 4;
                area = 0.5 * (a + b) * height;
                System.out.println("Trapezium Area: " + area);
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}
