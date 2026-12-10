
import java.util.Scanner;

public class Main {
    static final int TAILLETABLEAU = 10;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        char[][] plateau = creerPlateau();
        initPlacerPieces(plateau);
        afficherPlateau(plateau);
    }

    //===== Création plateau initial =====

    /**
     * Crée et initialise un tableau de caractères à deux dimensions
     * de taille 10x10 représentant un damier.
     *
     * Alterne les cases claires et foncées selon leur position :
     * - 'C' représente une case claire.
     * - 'F' représente une case foncée.
     *
     * @return un tableau de caractères de taille 10x10 représentant le plateau.
     */
    public static char[][] creerPlateau() {
        char[][] plateau = new char[TAILLETABLEAU][TAILLETABLEAU];

        for (int ligne = 0; ligne < TAILLETABLEAU; ligne++) {
            for (int colonne = 0; colonne < TAILLETABLEAU; colonne++) {
                if (ligne % 2 == 0) {
                    if (colonne % 2 == 0) {
                        plateau[ligne][colonne] = 'C';
                    } else {
                        plateau[ligne][colonne] = 'F';
                    }
                } else {
                    if (colonne % 2 != 0) {
                        plateau[ligne][colonne] = 'C';
                    } else {
                        plateau[ligne][colonne] = 'F';
                    }
                }
            }
        }

        return plateau;
    }

    /**
     * Place les pièces sur le plateau en modifiant directement
     * les quatre premières et les quatre dernières lignes.
     *
     * @param plateau le tableau représentant le damier à initialiser.
     */
    public static void initPlacerPieces(char[][] plateau) {
        for (int ligne = 0; ligne < 4; ligne++) {
            for (int colonne = 0; colonne < TAILLETABLEAU; colonne++) {
                if (plateau[ligne][colonne] == 'F') {
                    plateau[ligne][colonne] = 'n';
                }
            }
        }

        for (int ligne = 9; ligne >= 6; ligne--) {
            for (int colonne = 0; colonne < TAILLETABLEAU; colonne++) {
                if (plateau[ligne][colonne] == 'F') {
                    plateau[ligne][colonne] = 'b';
                }
            }
        }
    }

    //===== Gestion des saisies =====

    public static int saisieCoordonnees() {
        int valeur = 0;

        do {
            valeur = sc.nextInt();
        } while (valeur < 1 || valeur > 10);

        return valeur - 1;
    }

    public static int[] selectionPiece(char[][] plateau, char joueur) {
        int[] coordPiece = new int[2];
        int selectionLigne = 0;
        int selectionColonne = 0;

        do {
            System.out.println("Selectionnez un pion : ");

            System.out.print("Entrez la valeur de la ligne : ");
            selectionLigne = saisieCoordonnees();

            System.out.print("Entrez la valeur de la colonne : ");
            selectionColonne = saisieCoordonnees();

        } while (!estLeBonJoueur(plateau, joueur, selectionLigne, selectionColonne)
                || !deplacementPossible(plateau, selectionLigne, selectionColonne));

        coordPiece[0] = selectionLigne;
        coordPiece[1] = selectionColonne;

        return coordPiece;
    }

    public static boolean estDansLePlateau(int ligne, int colonne) {
        return ligne <= 9 && ligne >= 0
                && colonne <= 9 && colonne >= 0;
    }

    public static boolean deplacementPossible(char[][] plateau, int ligne, int colonne) {
        int direction = 0;

        if (plateau[ligne][colonne] == 'b') {
            direction = -1;
        } else if (plateau[ligne][colonne] == 'n') {
            direction = 1;
        }

        if ((estDansLePlateau(ligne + direction, colonne + 1)
                && plateau[ligne + direction][colonne + 1] == 'F')
                || (estDansLePlateau(ligne + direction, colonne - 1)
                && plateau[ligne + direction][colonne - 1] == 'F')) {
            return true;
        }
        // Dames - en développement

        return false;
    }

    public static boolean estLeBonJoueur(char[][] plateau, char joueur, int ligne, int colonne) {
        if (joueur == 'B' && (plateau[ligne][colonne] == 'B' || plateau[ligne][colonne] == 'b')) {
            return true;
        } else if (joueur == 'N' && (plateau[ligne][colonne] == 'N' || plateau[ligne][colonne] == 'n')) {
            return true;
        } else {
            return false;
        }
    }

    public static int[] selectionDestionation(char[][] plateau, int[] piece) {
        int selectionLigne = 0;
        int selectionColonne = 0;

        System.out.println("Selectionnez la case : ");

        System.out.print("Entrez la valeur de la ligne : ");
        selectionLigne = saisieCoordonnees();

        System.out.print("Entrez la valeur de la colonne : ");
        selectionColonne = saisieCoordonnees();

        return new int[]{piece[0], piece[1], selectionLigne, selectionColonne};
    }

    //===== Règles de mouvements (en cours de développement) =====

    public static void bougerPieces(char[][] plateau, int[] coordMouvPieces) {

    }

    //===== Affichage =====

    /**
     * Affiche le plateau de jeu dans la console avec des repères
     * horizontaux et verticaux allant de 1 à 10.
     *
     * @param plateau le tableau représentant le damier à afficher.
     */
    public static void afficherPlateau(char[][] plateau) {
        System.out.println("\t1\t2\t3\t4\t5\t6\t7\t8\t9\t10\t");
        System.out.println("  ┌────────────────────────────────────────┐");

        for (int ligne = 0; ligne < TAILLETABLEAU; ligne++) {
            if (ligne + 1 == 10) {
                System.out.print((ligne + 1) + "| ");
            } else {
                System.out.print((ligne + 1) + " | ");
            }

            for (int colonne = 0; colonne < TAILLETABLEAU; colonne++) {
                if (plateau[ligne][colonne] == 'F') {
                    System.out.print("-");
                } else if (plateau[ligne][colonne] == 'b') {
                    System.out.print("●");
                } else if (plateau[ligne][colonne] == 'n') {
                    System.out.print("○");
                } else if (plateau[ligne][colonne] == 'B') {
                    System.out.print("◆");
                } else if (plateau[ligne][colonne] == 'N') {
                    System.out.print("◇");
                } else {
                    System.out.print(" ");
                }

                if (colonne != 9) {
                    System.out.print("\t");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println("| " + (ligne + 1));
        }

        System.out.println("  └────────────────────────────────────────┘");
        System.out.println("\t1\t2\t3\t4\t5\t6\t7\t8\t9\t10\t");
    }
}
