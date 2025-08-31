import java.util.Scanner;

public class p4_2 {
    static class box {
        int length;
        int width;
        int height;

        void set_details(int l, int w, int h) {
            length = l;
            width = w;
            height = h;
        }

        int cube() {
            return this.length * this.width * this.height;
        }
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length");
        int l = sc.nextInt();
        System.out.println("enter the width");
        int w = sc.nextInt();
        System.out.println("enter the height");
        int h = sc.nextInt();
        box box1 = new box();
        box1.set_details(l, w, h);
        System.out.println(box1.cube());
    }
}
