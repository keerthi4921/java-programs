
public class FoodOrder {
    public static void main(String[] args) {
        int choice = 2;
        int quantity = 3;
        int price = 0;

        switch (choice) {
            case 1:
                price = 50;
                break;

            case 2:
                price = 80;
                break;

            case 3:
                price = 100;
                break;

            default:
                System.out.println("Invalid Item");
                return;
        }

        int bill = price * quantity;

        System.out.println("Total Bill: Rs." + bill);
    }
}
