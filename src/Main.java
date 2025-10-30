//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(6);

        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + String.format("%.2f", circle.calculateArea()));
        System.out.println("Circumference: " + String.format("%.2f", circle.calculateCircumference())+"\n");

        Rectangle rectangle = new Rectangle(2, 6);

        System.out.println("Height: " + rectangle.getHeight());
        System.out.println("Width: " + rectangle.getWidth());
        System.out.println("Area: " + String.format("%.2f", rectangle.calculateArea()));
        System.out.println("Perimeter: " + String.format("%.2f", rectangle.calculateCircumference())+"\n");



        Triangle triangle = new Triangle(5, 6);

        System.out.println("Height: " + triangle.getHeight());
        System.out.println("Base: " + triangle.getBase());
        System.out.println("Area: " + String.format("%.2f", triangle.calculateArea()));
        System.out.println("Perimeter: " + String.format("%.2f", triangle.calculateCircumference()));


    }
}