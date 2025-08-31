class p2_11
{
public static void main(String args[])
{
int n=Integer.parseInt(args[0]);
System.out.println("even numbers between 1 to "+n);
for(int i=0;i<n;i++){
if(i%2==0){
System.out.print(i+" ");
}
}
int i=0;
System.out.println("\nodd numbers between 1 to "+n);
while(i<n){
if(i%2!=0){
System.out.print(i+" ");
}
i++;
}
System.out.println("\neven numbers between 1 to "+n);
i=0;
do{
if(i%2==0){
System.out.print(i+" ");
}
i++;
}while(i<n);
}
}