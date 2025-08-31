class p2_4 
{
public static void main(String args[]) {
int year=Integer.parseInt(args[0]);
if(year%4==0&&(year%400==0||year%100!=0)) {
System.out.println("The Year " + year + " is a leap year");
}else{
System.out.println("The Year " + year + " is not a leap year");
}
}
}