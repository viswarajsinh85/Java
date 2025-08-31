import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] inputArray = {1, 2, 3, 4, 5};
        int start = 0;
        int end = inputArray.length - 1;
        int temp;
        while (end > start) {
            temp = inputArray[start];
            inputArray[start] = inputArray[end];
            inputArray[end] = temp;
            end--;
            start++;
        }
        System.out.println("Reversed array: " + Arrays.toString(inputArray));
    }
}
