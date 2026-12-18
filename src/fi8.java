
import java.util.Scanner;

class Fraction {
    int numerator;
    int denominator;

    Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    Fraction add(Fraction other) {
        int num = numerator * other.denominator
                + other.numerator * denominator;

        int den = denominator * other.denominator;

        int a = Math.abs(num);
        int b = Math.abs(den);

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        int gcd = a;

        num /= gcd;
        den /= gcd;

        if (den < 0) {
            num = -num;
            den = -den;
        }

        return new Fraction(num, den);
    }

    public String toString() {
        return numerator + "/" + denominator;
    }
}

public class fi8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Fraction f1 = new Fraction(sc.nextInt(), sc.nextInt());
        Fraction f2 = new Fraction(sc.nextInt(), sc.nextInt());

        if (f1.denominator == 0 || f2.denominator == 0) {
            System.out.println("Invalid fraction");
            return;
        }

        System.out.println(f1.add(f2));
    }
}
