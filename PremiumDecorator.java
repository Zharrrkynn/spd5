package Decorator;

public class PremiumDecorator extends CourseDecorator {
    public PremiumDecorator(Course course) {
        super(course);
    }

    @Override
    public String getDescription() {
        return course.getDescription() + " + Premium Support";
    }

    @Override
    public double getPrice() {
        return course.getPrice() + 50.0;
    }
}
