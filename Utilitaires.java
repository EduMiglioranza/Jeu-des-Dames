import java.util.ArrayList;
import java.util.List;

public class Utilitaires {
    
    public static int saisieEntier(int vMin, int vMax) {
        int valeur = 0;
        boolean valide = false;

        while (!valide) {
            if (Constantes.sc.hasNextInt()) {
                valeur = Constantes.sc.nextInt();
                if (valeur >= vMin && valeur <= vMax) {
                    valide = true;
                }else{
                    System.out.println("Valeur invalide, entrez un nombre entre " + vMin + " et " + vMax + " : ");
                }
            }else{
                Constantes.sc.next();
                System.out.println("Ce n'est pas un nombre, réessayez : ");
            }
        }

	    return valeur;
    }

    public static boolean estDansLePlateau(int ligne, int colonne) {
        return ligne <= 9 && ligne >= 0
                && colonne <= 9 && colonne >= 0;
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


    //trouver la valeur d'une case aux coordonnées entrées
    public static char trouverValCase(char[][] plateau, int ligne, int colonne, int[]direction){

        if(estDansLePlateau(ligne + direction[0] ,colonne + direction[1])){
            return plateau[ligne + direction[0]][colonne + direction[1]];
        }

        return 'V'; //vide inexistant
    }


    public static List<int[]> caseLibresAutour(char[][] plateau, int ligne, int colonne) {

        char piece = plateau[ligne][colonne];
        List<int[]> listeDesCasePossibles = new ArrayList<>();
        
        if (Character.isLowerCase(piece)) {
            if (piece == 'b') {

                if (trouverValCase(plateau, ligne, colonne, Constantes.HAUT_DROITE) == Constantes.CASE_FONCEE) {
                    listeDesCasePossibles.add(new int[]{Constantes.HAUT_DROITE[0], Constantes.HAUT_DROITE[1], 
                        ligne + Constantes.HAUT_DROITE[0], colonne + Constantes.HAUT_DROITE[1]});
                }

                if (trouverValCase(plateau, ligne, colonne, Constantes.HAUT_GAUCHE) == Constantes.CASE_FONCEE) {
                    listeDesCasePossibles.add(new int[]{Constantes.HAUT_GAUCHE[0], Constantes.HAUT_GAUCHE[1], 
                        ligne + Constantes.HAUT_GAUCHE[0], colonne + Constantes.HAUT_GAUCHE[1]});
                }

            } else {

                if (trouverValCase(plateau, ligne, colonne, Constantes.BAS_DROITE) == Constantes.CASE_FONCEE) {
                    listeDesCasePossibles.add(new int[]{Constantes.BAS_DROITE[0], Constantes.BAS_DROITE[1], 
                        ligne + Constantes.BAS_DROITE[0], colonne + Constantes.BAS_DROITE[1]});
                }
                if (trouverValCase(plateau, ligne, colonne, Constantes.BAS_GAUCHE) == Constantes.CASE_FONCEE) {
                    listeDesCasePossibles.add(new int[]{Constantes.BAS_GAUCHE[0], Constantes.BAS_GAUCHE[1], 
                        ligne + Constantes.BAS_GAUCHE[0], colonne + Constantes.BAS_GAUCHE[1]});
                }

            }

        } else {

            if (trouverValCase(plateau, ligne, colonne, Constantes.HAUT_DROITE) == Constantes.CASE_FONCEE) {
                listeDesCasePossibles.add(new int[]{Constantes.HAUT_DROITE[0], Constantes.HAUT_DROITE[1], 
                    ligne + Constantes.HAUT_DROITE[0], colonne + Constantes.HAUT_DROITE[1]});
            }

            if (trouverValCase(plateau, ligne, colonne, Constantes.HAUT_GAUCHE) == Constantes.CASE_FONCEE) {
                listeDesCasePossibles.add(new int[]{Constantes.HAUT_GAUCHE[0], Constantes.HAUT_GAUCHE[1], 
                    ligne + Constantes.HAUT_GAUCHE[0], colonne + Constantes.HAUT_GAUCHE[1]});
            }

            if (trouverValCase(plateau, ligne, colonne, Constantes.BAS_DROITE) == Constantes.CASE_FONCEE) {
                listeDesCasePossibles.add(new int[]{Constantes.BAS_DROITE[0], Constantes.BAS_DROITE[1], 
                    ligne + Constantes.BAS_DROITE[0], colonne + Constantes.BAS_DROITE[1]});
            }

            if (trouverValCase(plateau, ligne, colonne, Constantes.BAS_GAUCHE) == Constantes.CASE_FONCEE) {
                listeDesCasePossibles.add(new int[]{Constantes.BAS_GAUCHE[0], Constantes.BAS_GAUCHE[1], 
                    ligne + Constantes.BAS_GAUCHE[0], colonne + Constantes.BAS_GAUCHE[1]});
            }

        }

        return listeDesCasePossibles;
    }

    public static boolean deplacementPossible(List<int[]> listeDesCasesDispo) {

        return !listeDesCasesDispo.isEmpty();
    }

    public static String nomDirection (int[] coordonnees){
        
        String direction;

        if (coordonnees[0] == -1) {
            direction = "Haut";
        }else{
            direction = "Bas";
        }

        if (coordonnees[1] == -1) {
            direction += " Gauche";
        }else{
            direction += " Droite";
        }

        return direction;
    }

    public static void deplacerPiece(char[][] plateau, int departligne, int departColonne, int arriveLigne, int arriveColonne){

        char pivot = plateau[departligne][departColonne];

        plateau[departligne][departColonne] = Constantes.CASE_FONCEE;
        plateau[arriveLigne][arriveColonne] = pivot;
    }
}
