import java.util.Scanner;

public class p4_4 {
    static class Student {
        int roll_no;
        int age;
        double height;
        double weight;
        double contact;

        Student(int r, int a, double h, double w, double c) {
            roll_no = r;
            age = a;
            height = h;
            weight = w;
            contact = c;
        }

        void get_info() {
            System.out.println("roll no:- " + roll_no + "\nage:- " + age + "\nheight:- " + height + "\nweight:-"
                    + weight + "\ncontact no:- " + contact);
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Student s[] = new Student[5];
        for (int i = 0; i < 5; i++) {
            System.out.println("enter the deatils of student " + (i + 1));
            System.out.print("Enter the roll no:- ");
            int r = sc.nextInt();
            System.out.print("Enter the age:- ");
            int a = sc.nextInt();
            System.out.print("Enter the height:- ");
            double h = sc.nextDouble();
            System.out.print("Enter the weight:- ");
            double w = sc.nextDouble();
            System.out.print("Enter the contact no:- ");
            double n = sc.nextDouble();
            s[i] = new Student(r, a, h, w, n);
        }
        for (int i = 0; i < 5; i++) {
            s[i].get_info();
        }
    }
}
