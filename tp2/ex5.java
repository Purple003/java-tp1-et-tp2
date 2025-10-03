package tp2;

import java.util.Scanner;

public class ex5 {
    public static boolean estCirculaire(int[] t) {
        int n = t.length;
        boolean[] present = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (t[i] < 1 || t[i] > n) return false;
            if (present[t[i]-1]) return false;
            present[t[i]-1] = true;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().split(" ");
        int n = parts.length;
        int[] t = new int[n];
        for (int i = 0; i < n; i++) t[i] = Integer.parseInt(parts[i]);

        System.out.println(estCirculaire(t) ? "Oui" : "Non");
    }
}
