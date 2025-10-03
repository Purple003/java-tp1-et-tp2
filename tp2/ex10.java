package tp2;
import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                m[i][j] = sc.nextInt();

        int s = m[0][0] + m[0][1] + m[0][2]; // somme de référence
        boolean magique = true;

        for (int i = 0; i < 3; i++) {
            int ligne = m[i][0] + m[i][1] + m[i][2];
            int col = m[0][i] + m[1][i] + m[2][i];
            if (ligne != s || col != s) {
                magique = false;
                break;
            }
        }

        int diag1 = m[0][0] + m[1][1] + m[2][2];
        int diag2 = m[0][2] + m[1][1] + m[2][0];
        if (diag1 != s || diag2 != s) magique = false;

        System.out.println(magique ? "Oui" : "Non");
    }
}
