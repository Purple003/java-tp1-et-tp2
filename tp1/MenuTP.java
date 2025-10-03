import java.util.Scanner;

public class MenuTP {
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
            System.out.print("Votre choix : ");

            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    System.out.print("Entrez deux nombres : ");
                    int a1 = sc.nextInt();
                    int b1 = sc.nextInt();
                    System.out.println("Résultat = " + (a1 + b1));
                    break;

                case 2:
                    System.out.print("Entrez deux nombres : ");
                    int a2 = sc.nextInt();
                    int b2 = sc.nextInt();
                    System.out.println("Résultat = " + (a2 * b2));
                    break;

                case 3:
                    System.out.print("Combien de nombres ? ");
                    int n = sc.nextInt();
                    double somme = 0;
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nombre " + (i + 1) + " : ");
                        somme += sc.nextDouble();
                    }
                    System.out.println("Moyenne = " + (somme / n));
                    break;

                case 4:
                    System.out.print("Entrez trois nombres : ");
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    int z = sc.nextInt();
                    int max = x;
                    if (y > max) max = y;
                    if (z > max) max = z;
                    System.out.println("Le plus grand = " + max);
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
