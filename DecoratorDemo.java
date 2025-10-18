package Decorator;

public class DecoratorDemo {
    public static void main(String[] args) {
        Course course = new BasicCourse();
        course = new PremiumDecorator(course);
        course = new CertificateDecorator(course);

        System.out.println("Course: " + course.getDescription());
        System.out.println("Total Price: $" + course.getPrice());
    }
}
