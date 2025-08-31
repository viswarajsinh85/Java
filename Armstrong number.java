class p2_6{
public static void main(String args[]){
int n=Integer.parseInt(args[0]);
int a,arm=0,temp;
temp=n;
while(n!=0){
a=n%10;
arm=arm+(a*a*a);
n=n/10;
}
if(arm==temp)
System.out.println(temp+" is a armstrong number ");
else
System.out.println(temp+" is not a armstrong number ");
}
}
