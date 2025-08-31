import java.util.Scanner;
public class p5_4 {
 interface A{
 abstract void Me();
 }
 interface B{
 abstract void You();
 }
 static class ABC implements A,B{
 public void Me(){
 System.out.println("Good morning");
 }
 public void You(){
 System.out.println("Hello world");
 }
 }
 public static void main(String args[]){
// Scanner sc=new Scanner(System.in);
 ABC G=new ABC();
 G.Me();
 G.You(); 
 }
}