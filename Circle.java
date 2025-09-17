
public class Circle {

    double radius;

    Circle() {
        this.radius = 7.0;
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    void Area() {
        double area = 3.14 * radius * radius;
        System.out.println("area: " + area);
    }

    void display() {
        System.out.println("Radius: " + radius);
    }

    public static void main(String[] args) {
        Circle c = new Circle();
        Circle c1 = new Circle(10.5);
        c.display();
        c1.display();
        c.Area();

    }
}
