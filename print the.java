import java.util.*;
class p2_1
{
/**
 * @param args
 */
public static void main(String args[])
{
int a=Integer.parseInt(args[0]);
int b=Integer.parseInt(args[1]);
int maxNum = Math.max(a, b);
if(a>b){
System.out.println(maxNum+" is maximum");
}else if(b>a){
System.out.println(maxNum+" is maximum");
}
}
}