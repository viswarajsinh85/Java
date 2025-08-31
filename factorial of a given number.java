class p2_5{
 public static void main(String args[]) {
 int n;
 n=Integer.parseInt(args[0]);
 long fact=1;
 for(int i=1;i<=n;i++){
 fact=fact*i;
 }
 System.out.println(n+"!="+fact);
 }
}
