import java.util.Scanner;

public class p4_3 {

    static class Equation {
        double a, b, c, delta;
        double root;

        void Get_info(double a, double b, double c, double d) {
            this.a = a;
            this.b = b;
            this.c = c;
            this.delta = d;
            root = Math.sqrt(this.delta);
        }

        void Equal_values() {
            double x = -b / (2 * a);
            System.out.println("Roots are real and equal " + x);
        }

        void Imaginary() {
            System.out.println("Roots are imaginary");
            double x = Math.sqrt(this.delta * (-1)) / (2 * a);
            double y = Math.sqrt(this.delta * (-1)) / (2 * a);
            double z = -b / (2 * a);
            System.out.println("Two imaginary roots are " + z + "+" + x + "i" + " and " + z + "+" + y + "i");
        }

        void Real() {
            double x = (-b + root) / (2 * a);
            double y = (-b - root) / (2 * a);
            System.out.println("Two real roots are " + x + " and " + y);
        }
    }

    public static void main(String args[]) {
        double a, b, c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a,b and c");
        a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();
        double delta = (b * b) - (4 * a * c);
        Equation obj1 = new Equation();
        obj1.Get_info(a, b, c, delta);
        if (delta > 0) {
            obj1.Real();
        } else if (delta < 0) {
            obj1.Imaginary();
        } else {
            obj1.Equal_values();
        }
    }
}
