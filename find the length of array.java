import java.util.Scanner;
public class p3_1{
 public static void main(String[] args) {
 Scanner sc= new Scanner(System.in);
 System.out.print("Enter the length of the array: ");
 int length = sc.nextInt();
 int[] array = new int[length];
 System.out.println("Enter " + length + " elements:");
 for (int i = 0; i < length; i++) {
 System.out.print("Element " + (i + 1) + ": ");
 array[i] = sc.nextInt();
 }
 System.out.println("Elements of the array:");
 for (int i = 0; i < length; i++) {
 System.out.println("Element " + (i + 1) + ": " + array[i]);
 }
 }
}