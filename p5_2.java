import java.util.Scanner;
public class p5_2 {
static class Worker {
 String Name;
 float Basic;
 Worker(String n, float f) {
 Name = n;
 Basic = f;
 }
 void display() {
 System.out.println("Name: " + Name);
 System.out.println("Basic: " + Basic);
 }
}
static class Wages extends Worker {
 float hours;
 float rate;
 Wages(String n, float f, float h, float r) {
 super(n, f);
 hours = h;
 rate = r;
 }
 double overtime() {
 return hours * rate;
 }
void display() {
 double overtimeAmount = overtime();
 double wage = Basic + overtimeAmount;
 System.out.println("Name: " + Name);
 System.out.println("Basic: " + Basic);
 System.out.println("Overtime Amount: " + overtimeAmount);
 System.out.println("Total Earnings: " + wage);
 }
}
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the name of the worker: ");
 String name = sc.nextLine();
 System.out.println("Enter the Basic pay: ");
 float basic = sc.nextFloat();
 System.out.println("Enter the overtime hours: ");
 float hours = sc.nextFloat();
 System.out.println("Enter the rate: ");
 float rate = sc.nextFloat();
 Wages ww1 = new Wages(name, basic, hours, rate);
 ww1.display();
 }
}
