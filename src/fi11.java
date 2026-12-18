
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

class Date implements Comparable<Date> {
    int day;
    int month;
    int year;

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    boolean isValidDate() {
        try {
            LocalDate.of(year, month, day);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    void updateDate(int d, int m, int y) {
        Date newDate = new Date(d, m, y);

        if (newDate.isValidDate()) {
            day = d;
            month = m;
            year = y;
        } else {
            System.out.println("Invalid date!");
        }
    }

    String getDayOfWeek() {
        if (!isValidDate()) {
            return "Invalid date";
        }

        LocalDate date = LocalDate.of(year, month, day);
        DayOfWeek dayOfWeek = date.getDayOfWeek();

        return dayOfWeek.toString();
    }

    long calculateDifference(Date otherDate) {
        if (!isValidDate() || !otherDate.isValidDate()) {
            return -1;
        }

        LocalDate date1 = LocalDate.of(year, month, day);
        LocalDate date2 = LocalDate.of(
                otherDate.year,
                otherDate.month,
                otherDate.day
        );

        return Math.abs(ChronoUnit.DAYS.between(date1, date2));
    }

    void printDate() {
        if (!isValidDate()) {
            System.out.println("Invalid date!");
            return;
        }

        LocalDate date = LocalDate.of(year, month, day);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);

        System.out.println(date.format(formatter));
    }

    @Override
    public int compareTo(Date other) {
        if (year != other.year) {
            return Integer.compare(year, other.year);
        }

        if (month != other.month) {
            return Integer.compare(month, other.month);
        }

        return Integer.compare(day, other.day);
    }
}

public class fi11 {
    public static void main(String[] args) {

        Date date1 = new Date(1, 1, 2023);
        Date date2 = new Date(15, 5, 2024);
        Date invalidDate = new Date(31, 2, 2023);

        System.out.println("Checking dates:");

        System.out.println(date1.isValidDate());
        System.out.println(date2.isValidDate());
        System.out.println(invalidDate.isValidDate());

        System.out.println("Updating date:");
        date1.updateDate(10, 3, 2023);
        date1.printDate();

        System.out.println("Day of week:");
        System.out.println(date1.getDayOfWeek());

        System.out.println("Difference:");
        System.out.println(date1.calculateDifference(date2));

        System.out.println("Sorting dates:");

        ArrayList<Date> dates = new ArrayList<>();

        dates.add(new Date(20, 5, 2023));
        dates.add(new Date(10, 1, 2022));
        dates.add(new Date(15, 3, 2024));
        dates.add(new Date(5, 8, 2022));

        Collections.sort(dates);

        for (Date d : dates) {
            d.printDate();
        }
    }
}
