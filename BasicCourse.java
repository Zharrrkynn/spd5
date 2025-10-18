package Decorator;

public class BasicCourse implements Course {
    public String getDescription() {
        return "Basic Course";
    }

    public double getPrice() {
        return 100.0;
    }
}
