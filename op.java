import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class op {
    public static void main(String[] args)throws Exception {
        Scanner sc = new Scanner(System.in);
        int date = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();
        int date1 = sc.nextInt();
        int month1 = sc.nextInt();
        int year1 = sc.nextInt();

        LocalDate d1 = LocalDate.of(year, month, date);
        LocalDate d2 = LocalDate.of(year1, month1, date1);

        long days = ChronoUnit.DAYS.between(d1, d2);
        System.out.println(days);
        sc.close();
    }
}
