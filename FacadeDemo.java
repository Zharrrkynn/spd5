package Facade;

public class FacadeDemo {
    public static void main(String[] args) {
        EducationFacade system = new EducationFacade();
        system.enrollStudent("Alice", "Java Programming");
    }
}
