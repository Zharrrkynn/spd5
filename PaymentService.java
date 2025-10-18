package Facade;

public class PaymentService {
    public void pay(String student, double amount) {
        System.out.println(student + " paid $" + amount);
    }
}
