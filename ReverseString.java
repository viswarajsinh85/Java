import java.util.*;
public class ReverseString {
    public static void main(String[] args) {
        String input = "Hello World!";
        char[] inputArray = input.toCharArray();
        int start = 0;
        int end = inputArray.length - 1;
        char temp;
        while (end > start) {
            temp = inputArray[start];
            inputArray[start] = inputArray[end];
            inputArray[end] = temp;
            end--;
            start++;
        }
        String reversedString = new String(inputArray);
        System.out.println("Reversed string: " + reversedString);
    }
}
