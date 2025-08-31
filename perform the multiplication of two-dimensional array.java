import java.util.Scanner;
public class p3_2 {
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 int[][] matrixA = new int[3][3];
 int[][] matrixB = new int[3][3];
 System.out.println("Enter elements for matrix A:");
for (int i = 0; i < 3; i++) {
 for (int j = 0; j < 3; j++) {
 System.out.print("Element A[" +i+ "][" +j+ "]: ");
 matrixA[i][j] = scanner.nextInt();
 
}
 
}
 System.out.println("Enter elements for matrix B:");
 for (int i = 0; i < 3; i++) {
 for (int j = 0; j < 3; j++) {
 System.out.print("Element B[" +i+ "][" +j+ "]: ");
 matrixB[i][j] = scanner.nextInt();
 
}
 
}
 int[][] result = new int[3][3];
 for (int i = 0; i < 3; i++) {
 for (int j = 0; j < 3; j++) {
 int sum = 0;
 for (int k = 0; k < 3; k++) {
 sum += matrixA[i][k] * matrixB[k][j];
 
}
 result[i][j] = sum;
 
}
 
}
 System.out.println("Result of matrix multiplication:");
 for (int i = 0; i < 3; i++) {
 for (int j = 0; j < 3; j++) {
 System.out.print(result[i][j] + " ");
 
}
 System.out.println();
 
}
 
}
}