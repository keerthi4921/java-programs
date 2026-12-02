
public class TrafficSignal {
    public static void main(String[] args) {
        String signal = "RED";

        switch (signal) {
            case "RED":
                System.out.println("STOP");
                break;

            case "YELLOW":
                System.out.println("WAIT");
                break;

            case "GREEN":
                System.out.println("GO");
                break;

            default:
                System.out.println("Invalid Signal");
        }
    }
}
