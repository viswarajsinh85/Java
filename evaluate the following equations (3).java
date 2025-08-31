public class p1_3_3 {
    public static void main(String[] args) {
        int a=8;
        int b=9;
        Double x=(double) 2;
        Double side = Math.sqrt(a*a+b*b-2*a*b*Math.cos(x));
        System.out.println(side);
    }
}
