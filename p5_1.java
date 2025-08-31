import java.util.Scanner;

public class p5_1 {
    static class Room {
        float breadth;
        float length;

        Room() {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the length");
            this.length = sc.nextFloat();
            System.out.println("Enter the breadth");
            this.breadth = sc.nextFloat();
        }

        void area() {
            System.out.println(breadth * length);
        }
    }

    static class Bedroom extends Room {
        float height;

        Bedroom() {
            super();
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the height");
            this.height = sc.nextFloat();
        }

        void volume() {
            System.out.println(breadth * length * height);
        }
    }

    public static void main(String args[]) {
        Room r = new Room();
        r.area();
        Bedroom b = new Bedroom();
        b.volume();
    }
}
