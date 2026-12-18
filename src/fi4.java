
import java.util.Scanner;

class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    int getTemperature() {
        return value;
    }

    public String toString() {
        return city + " " + value;
    }
}

public class fi4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Temperature[] records = new Temperature[n];

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            String city = sc.next();
            int value = sc.nextInt();

            records[i] = new Temperature(city, value);

            if (records[i].getTemperature() > max) {
                max = records[i].getTemperature();
            }
        }

        for (Temperature t : records) {
            if (t.getTemperature() == max) {
                System.out.println(t);
            }
        }
    }
}
