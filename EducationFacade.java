package Facade;

public class EducationFacade {
    private final PaymentService payment;
    private final CourseService course;
    private final NotificationService notify;

    public EducationFacade() {
        payment = new PaymentService();
        course = new CourseService();
        notify = new NotificationService();
    }

    public void enrollStudent(String student, String courseName) {
        payment.pay(student, 100.0);
        course.register(student, courseName);
        notify.send(student, "You have successfully enrolled in " + courseName);
    }
}
