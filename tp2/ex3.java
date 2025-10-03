package tp2;
import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] m = new int[n][n];

        int val = 1, top = 0, left = 0, bottom = n - 1, right = n - 1;
        while (val <= n * n) {
            for (int j = left; j <= right; j++) m[top][j] = val++;
            top++;
            for (int i = top; i <= bottom; i++) m[i][right] = val++;
            right--;
            for (int j = right; j >= left; j--) m[bottom][j] = val++;
            bottom--;
            for (int i = bottom; i >= top; i--) m[i][left] = val++;
            left++;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) System.out.print(m[i][j] + " ");
            System.out.println();
        }
    }
}
