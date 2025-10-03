package tp2;

import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().split(" ");
        int[] t = new int[parts.length];
        for (int i = 0; i < parts.length; i++) t[i] = Integer.parseInt(parts[i]);

        int maxSoFar = t[0], maxEndingHere = t[0];
        for (int i = 1; i < t.length; i++) {
            maxEndingHere = Math.max(t[i], maxEndingHere + t[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        System.out.println(maxSoFar);
    }
}
