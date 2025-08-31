import java.util.Scanner;
public class p3_4 {
 public static void main(String args[]){
 Scanner sc=new Scanner(System.in);
 System.out.println("Enter the length of array");
 int m=sc.nextInt();
 int a[]=new int[m];
 System.out.println("Enter the values you want to store in array");
 for(int i=0;i<m;i++) {
 a[i]=sc.nextInt();
 }
 for(int i=0;i<m;i++){
 for(int j=i+1;j<m;j++){
 if(a[i]>a[j]){
 int temp=a[i];
 a[i]=a[j];
 a[j]=temp;
 }
 }
 }
 System.out.println("sorted array");
 for(int i=0;i<m;i++) {
 System.out.println(a[i]);
 }
 }
}
