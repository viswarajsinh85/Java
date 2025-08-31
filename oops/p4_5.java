import java.util.Scanner;

public class p4_5 {
    static class Exam {
        String student_name;
        int roll_no;
        double sub_code;
        String sub_name;
        int internal_marks;
        int external_marks;

        Exam(String n, int r, double scode, String sname, int imarks, int emarks) {
            student_name = n;
            roll_no = r;
            sub_code = scode;
            sub_name = sname;
            internal_marks = imarks;
            external_marks = emarks;
        }

        int Calculate_result() {
            return (internal_marks + external_marks) / 2;
        }

        void Show_result() {
            System.out.println("total marks is " + Calculate_result());
        }
    }

    public static void main(String args[]) {
        System.out.println("enter the number of students you want to store data of");
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        Exam s[] = new Exam[m];
        for (int i = 0; i < m; i++) {
            System.out.println("enter the deatils of student " + (i + 1));
            System.out.print("Enter the student name:- ");
            String n = sc.next();
            System.out.print("Enter the roll no:- ");
            int r = sc.nextInt();
            System.out.print("Enter the subject code:- ");
            double scode = sc.nextDouble();
            System.out.print("Enter the subject name:- ");
            String sname = sc.next();
            System.out.print("Enter the internal marks:- ");
            int imarks = sc.nextInt();
            System.out.print("Enter the external marks:- ");
            int emarks = sc.nextInt();
            s[i] = new Exam(n, r, scode, sname, imarks, emarks);
        }
        for (int i = 0; i < m; i++) {
            s[i].Show_result();
        }
    }
}