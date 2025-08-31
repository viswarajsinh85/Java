import java.lang.String;
public class p3_5 {
 public static void main(String args[]){
 String str1="hello!";
 String str2="world";
 String str4="CHEER UP";
 System.out.println(str1.equals(str2));
 String str3=str1.concat(str2);
 System.out.println(str3);
 System.out.println(str3.substring(6));
 System.out.println(str1.contains("l"));
 System.out.println(str1.toUpperCase());
 System.out.println(str4.toLowerCase());
 System.out.println(str1.replace("o","oooo"));
 System.out.println(str1.indexOf("o"));
 }
}