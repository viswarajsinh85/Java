import java.util.*;
public class p3_3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of array");
        int m = sc.nextInt();
        int a[] = new int[m];
        System.out.println("Enter the values you want to store in array");
        for (int i = 0; i < m; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter the element you want to delete");
        int n = sc.nextInt();
        for (int i = 0; i < m; i++) {
            if (a[i] == n) {
                for (int j = i; j < m - 1; j++) {
                    a[j] = a[j + 1];
                }
                m--;
            }
        }
        if (m == a.length) {
            System.out.println("Element not found");
        }
        System.out.println("New array");
        for (int i = 0; i < m; i++) {
            System.out.println(a[i]);
        }
    }
}
