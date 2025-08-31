import java.util.Scanner;

public class p4_6 {
    static void interest(double amt, int irate) {
        double i = amt * irate / 100;
        System.out.println("interset of 1 year is " + i);
    }

    static void interest(double amt, int irate, int year) {
        double i = amt * irate * year / 100;
        System.out.println("interset of " + year + " year is " + i);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the amount");
        double amt = sc.nextDouble();
        System.out.println("enter the interest rate");
        int irate = sc.nextInt();
        System.out.println("enter the number of years");
        int year = sc.nextInt();
        interest(amt, irate);
        interest(amt, irate, year);
    }
}
