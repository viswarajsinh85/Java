import java.util.Scanner;
import java.lang.*;
public class p4_7 {
 static void area(int l,int b){
 double r=l*b;
 System.out.println("area of rectangle is "+r);
 }
 static void area(float s1,float s2,float s3){
 float s=(s1+s2+s3)/2;
 double A=s*(s-s1)*(s-s2)*(s-s3);
 if(A<0){
 A=A*-1;
 }
 A=Math.sqrt(A);
 System.out.println("area of rectangle is "+A);
 }
 static void area(int r){
 double A=4*(3.14*r*r*r)/3;
 System.out.println("area of sphere is "+A);
 }
 public static void main(String args[]){
 Scanner sc=new Scanner(System.in);
 System.out.println("Enter the length:- ");
 int l=sc.nextInt();
 System.out.println("Enter the width:- ");
 int b=sc.nextInt();
 System.out.println("Enter the length of side1 of a triangle:-");
 float s1=sc.nextFloat();
 System.out.println("Enter the length of side2 of a triangle:-");
 float s2=sc.nextFloat();
 System.out.println("Enter the length of side3 of a triangle:-");
 float s3=sc.nextFloat();
 System.out.println("Enter the radius of a sphere");
 int r=sc.nextInt();
 area(l,b);
 area(s1,s2,s3);
 area(r);
 }
}
