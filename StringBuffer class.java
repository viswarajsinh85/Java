import java.lang.String;
public class p3_6 {
 public static void main(String args[]){
 StringBuffer buff=new StringBuffer();
 buff.append("hello");
 buff.append(" ");
 buff.append("world");
 System.out.println(buff);
 buff.replace(6,11,"everyone");
 System.out.println(buff);
 buff.insert(5,"oo");
 System.out.println(buff);
 buff.delete(7,16);
 System.out.println(buff);
 buff.reverse();
 System.out.println(buff);
 }
}
