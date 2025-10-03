package tp2;

import java.util.Scanner;

public class ex7 {
    public static int majoritaire(int[] t) {
        int candidate = -1, count = 0;
        for (int x : t) {
            if (count == 0) {
                candidate = x;
                count = 1;
            } else if (x == candidate) {
                count++;
            } else {
                count--;
            }
        }
        count = 0;
        for (int x : t) if (x == candidate) count++;
        return count > t.length / 2 ? candidate : -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().split(" ");
        int[] t = new int[parts.length];
        for (int i = 0; i < parts.length; i++) t[i] = Integer.parseInt(parts[i]);

        System.out.println(majoritaire(t));
    }
}
