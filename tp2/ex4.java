package tp2;
import java.util.Scanner;

public class ex4 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre de lignes : ");
        int n = sc.nextInt();
        System.out.print("Nombre de colonnes : ");
        int m = sc.nextInt();

        int[][] mat = new int[n][m];
        System.out.println("Entrez la matrice ligne par ligne :");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                mat[i][j] = sc.nextInt();

        int maxArea = 0, maxI = 0, maxJ = 0, maxH = 0, maxW = 0;
        int[] h = new int[m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++)
                h[j] = mat[i][j] == 0 ? 0 : h[j] + 1;

            for (int left = 0; left < m; left++) {
                int minH = h[left];
                for (int right = left; right < m; right++) {
                    minH = Math.min(minH, h[right]);
                    int area = minH * (right - left + 1);
                    if (area > maxArea) {
                        maxArea = area;
                        maxI = i - minH + 1;
                        maxJ = left;
                        maxH = minH;
                        maxW = right - left + 1;
                    }
                }
            }
        }

        System.out.println("Plus grand rectangle de 1 :");
        System.out.println("Coordonnées coin supérieur gauche : (" + maxI + "," + maxJ + ")");
        System.out.println("Hauteur : " + maxH + ", Largeur : " + maxW);
        System.out.println("Surface : " + maxArea);
    }
}
