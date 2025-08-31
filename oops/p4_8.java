import java.util.Scanner;
public class p4_8 {
 public static void initialize(int[] arr) {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter the number of integers you want to store: ");
 int n = sc.nextInt();
 System.out.println("Enter the integers:");
 for (int i = 0; i < n; i++) {
 arr[i] = sc.nextInt();
 }
 }
 public static void initialize(float[] arr) {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter the number of floating numbers you want to store: ");
 int n = sc.nextInt();
 System.out.println("Enter the floating-point numbers:");
 for (int i = 0; i < n; i++) {
 arr[i] = sc.nextFloat();
 }
 }
public static void count(int[] arr, int d) {
 int count = 0;
 for (int num : arr) {
 if (num == d) {
 count++;
 }
 }
 System.out.println("Number "+d+" appear "+count+" time");
 }
 public static void count(float[] arr, float d) {
 int count = 0;
 for (float num : arr) {
 if (num == d) {
 count++;
 }
 }
 System.out.println("Number "+d+" appear "+count+" time");
 }
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
int[] ia = new int[20];
 float[] fa = new float[20];
 initialize(ia);
 initialize(fa);
 System.out.print("Enter a number to search in int array \n");
 int in = sc.nextInt();
 count(ia,in);
 System.out.print("Enter a number to search in float array \n");
 float fn = sc.nextFloat();
 count(fa,fn);
 }
}
