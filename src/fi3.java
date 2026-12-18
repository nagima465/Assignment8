
import java.util.Scanner;

class Rectangle {
    int width;
    int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    int area() {
        return width * height;
    }
}

public class fi3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int width = sc.nextInt();
            int height = sc.nextInt();

            Rectangle r = new Rectangle(width, height);

            System.out.println(r.area());
        }
    }
}
