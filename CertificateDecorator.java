package Decorator;

public class CertificateDecorator extends CourseDecorator {
    public CertificateDecorator(Course course) {
        super(course);
    }

    public String getDescription() {
        return course.getDescription() + " + Certificate";
    }

    public double getPrice() {
        return course.getPrice() + 20.0;
    }
}
