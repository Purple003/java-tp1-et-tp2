import java.util.Scanner;

public class ex2 {

    // Méthode Addition
    public static void addition(Scanner sc) {
        System.out.print("Entrez deux nombres : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Résultat = " + (a + b));
    }

    // Méthode Multiplication
    public static void multiplication(Scanner sc) {
        System.out.print("Entrez deux nombres : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Résultat = " + (a * b));
    }

    // Méthode Moyenne
    public static void moyenne(Scanner sc) {
        System.out.print("Combien de nombres voulez-vous entrer ? ");
        int n = sc.nextInt();
        double somme = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Nombre " + (i + 1) + " : ");
            somme += sc.nextDouble();
        }
        System.out.println("Moyenne = " + (somme / n));
    }

    // Méthode Trouver le plus grand
    public static void plusGrand(Scanner sc) {
        System.out.print("Entrez trois nombres : ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        int max = x;
        if (y > max) max = y;
        if (z > max) max = z;

        System.out.println("Le plus grand = " + max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            // Affichage du menu
            System.out.println("=== MENU PRINCIPAL ===");
            System.out.println("1. Addition");
            System.out.println("2. Multiplication");
            System.out.println("3. Moyenne");
            System.out.println("4. Trouver le plus grand");
            System.out.println("0. Quitter");
            System.out.print("Choisissez une option : ");

            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    addition(sc);
                    break;
                case 2:
                    multiplication(sc);
                    break;
                case 3:
                    moyenne(sc);
                    break;
                case 4:
                    plusGrand(sc);
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide !");
            }

            System.out.println();

        } while (choix != 0);

        sc.close();
    }
}
