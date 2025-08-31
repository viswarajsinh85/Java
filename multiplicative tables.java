class p2_12
{
public static void main(String args[])
{
int table=Integer.parseInt(args[0]);
int skip=Integer.parseInt(args[1]);
for(int i=1;;i++){
if(i==table+1){
break;
}
for(int j=1;j<=10;j++){
if(j==skip){
continue;
}
System.out.println(i+" * "+j+" = "+(i*j));
}
System.out.println(" ");
}
}
}