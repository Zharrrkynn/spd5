package Facade;

public class NotificationService {
    public void send(String student, String message) {
        System.out.println("Email to " + student + ": " + message);
    }
}
