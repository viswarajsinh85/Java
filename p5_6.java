public class p5_6 {
 interface A{
 abstract void AM();
 }
 interface B{
 abstract void BM();
 }
 interface C extends A,B {
}
 class D{
 void DM(){
 System.out.println("DM");
 
}
 
}
 static class E extends p5_6 implements C{
 public void AM(){
 System.out.println("AM");
 
}
 public void BM(){
 System.out.println("BM");
 
}
 void DM() {
 super.DM();
 
}
 
 
}
 public static void main(String args[]){
 E G=new E();
 G.AM();
 G.BM();
 G.DM();
 
}
void DM() {
}
@Override
public String toString() {
    return "p5_6 []";
}
}