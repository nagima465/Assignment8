
import java.util.Scanner;

class Circle {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }

    double circumference() {
        return 2 * Math.PI * radius;
    }
}

public class fi6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            double radius = sc.nextDouble();

            Circle c = new Circle(radius);

            System.out.printf("%.2f %.2f%n",
                    c.area(), c.circumference());
        }
    }
}
