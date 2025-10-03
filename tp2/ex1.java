package tp2;
import java.util.Scanner;

public class ex1{

    public static int longueurSousSuiteCroissante(int[] t) {
        int n = t.length;
        if (n == 0) return 0;

        // lis[i] = longueur de la plus longue sous-suite croissante finissant à l’indice i
        int[] lis = new int[n];
        for (int i = 0; i < n; i++) {
            lis[i] = 1; // chaque élément seul est une sous-suite de longueur 1
        }

        int max = 1;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (t[j] < t[i]) {
                    lis[i] = Math.max(lis[i], lis[j] + 1);
                }
            }
            max = Math.max(max, lis[i]);
        }

        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Lecture de la ligne d'entrée
        System.out.println("Entrez les entiers séparés par des espaces :");
        String[] parts = sc.nextLine().split(" ");
        int[] t = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            t[i] = Integer.parseInt(parts[i]);
        }

        System.out.println("Résultat : " + longueurSousSuiteCroissante(t));
        sc.close();
    }
}
