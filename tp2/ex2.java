package tp2;
import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().split(" ");
        int n = parts.length;
        int[] t = new int[n];
        for (int i = 0; i < n; i++) t[i] = Integer.parseInt(parts[i]);

        int[] maxLeft = new int[n];
        int[] minRight = new int[n];

        maxLeft[0] = t[0];
        for (int i = 1; i < n; i++) maxLeft[i] = Math.max(maxLeft[i-1], t[i]);

        minRight[n-1] = t[n-1];
        for (int i = n-2; i >= 0; i--) minRight[i] = Math.min(minRight[i+1], t[i]);

        System.out.print("Pivots : ");
        boolean first = true;
        for (int i = 0; i < n; i++) {
            if (t[i] >= maxLeft[i] && t[i] <= minRight[i]) {
                if (!first) System.out.print(", ");
                System.out.print(t[i]);
                first = false;
            }
        }
    }
}

