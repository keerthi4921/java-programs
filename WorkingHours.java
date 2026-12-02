
public class WorkingHours {
    public static void main(String[] args) {

        int loginHour = 9;
        int loginMinute = 30;

        int logoutHour = 18;
        int logoutMinute = 15;

        int login = loginHour * 60 + loginMinute;
        int logout = logoutHour * 60 + logoutMinute;

        int totalMinutes = logout - login;

        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;

        System.out.println("Working Hours: " + hours + " hours " + minutes + " minutes");
    }
}
