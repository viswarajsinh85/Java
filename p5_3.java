// baki 6e 
import java.util.Scanner;
public class p5_3 {
abstract class Shape{
 abstract void Area();
 }
 static class Triangle extends p5_3{
 float base;
 float height;
 void Area(){
 System.out.println("Area of triangle is "+(0.5*base*height));
 }
 }
 static class Rectangle extends p5_3{
 float length;
 float width;
 void Area(){
 System.out.println("Area of Rectangle is "+(length*width));
 }
 }
 static class Circle extends p5_3{
 float radius;
 void Area(){
 System.out.println("Area of circle is "+(3.14*radius*radius));
 }
 }
 public static void main(String args[]){
 Scanner sc=new Scanner(System.in);
 Triangle T1=new Triangle();
 System.out.println("Enter the base and height of a triangle:");
 T1.base=sc.nextFloat();
 T1.height=sc.nextFloat();
 T1.Area();
 Rectangle R1=new Rectangle();
 System.out.println("Enter the length and width of a rectangle:");
 R1.length=sc.nextFloat();
 R1.width=sc.nextFloat();
 R1.Area();
 Circle C1=new Circle();
 System.out.println("Enter radius of a circle:");
 C1.radius=sc.nextFloat();
 C1.Area();
 }
}

