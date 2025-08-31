import java.util.Scanner;

public class p4_1 {
    static class Date {
        int Day;
        String Month;
        int Year;

        void set_date(int D, String M, int Y) {
            Day = D;
            Month = M;
            Year = Y;
        }

        void get_date() {
            System.out.println(Day + "/" + Month + "/" + Year);
        }
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the day");
        int d = sc.nextInt();
        System.out.println("enter the month");
        String m = sc.next();
        System.out.println("enter the year");
        int y = sc.nextInt();
        Date date1 = new Date();
        date1.set_date(d, m, y);
        date1.get_date();
    }
}
