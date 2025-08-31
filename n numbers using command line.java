class p2_7{
 public static void main(String args[]) {
int n;
 n=Integer.parseInt(args[0]);
 int a=0;
 int b=1;
 int c=a+b;
 System.out.print(a+" "+b+" "+c+" ");
 for(int i=0;i<n;i++){
 a=b;
 b=c;
 c=a+b;
 System.out.print(c+" ");
 }
 }
}
