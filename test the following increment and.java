class p2_13
{
public static void main(String args[])
{
int i=7;
System.out.println(++i); // Pre-increment: Increments i and then prints it (i = 8)
System.out.println(i); // Prints the current value of i (i = 8)
System.out.println(i++); // Post-increment: Prints i and then increments it (i = 8, then becomes 9)
System.out.println(i); // Prints the current value of i (i = 9)
System.out.println(--i); // Pre-decrement: Decrements i and then prints it (i = 8)
System.out.println(i--); // Post-decrement: Prints i and then decrements it (i = 8, then becomes 7)
System.out.println(i); // Prints the current value of i (i = 7)
}
}