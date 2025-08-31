class p2_8{
 public static void main(String args[]) {
 int n;
 n=Integer.parseInt(args[0]);
 int a=0;
 for(int i=2;i<=n/2;i++){
 if(n%i==0){
 a=1;
 }
 }
 if(a==0){
 System.out.println("number "+n+" is a prime number");
 }else{
 System.out.println("number "+n+" is not a prime number");
 }
 }
}
