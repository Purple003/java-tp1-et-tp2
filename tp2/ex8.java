package tp2;

import java.util.Scanner;

public class ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().split(" ");
        int n = parts.length;
        int[] t = new int[n];
        for (int i = 0; i < n; i++) t[i] = Integer.parseInt(parts[i]);

        boolean[] present = new boolean[n+1];
        for (int x : t) if (x >= 1 && x <= n) present[x] = true;

        for (int i = 1; i <= n; i++) {
            if (!present[i]) System.out.print(i + " ");
        }
    }
}
