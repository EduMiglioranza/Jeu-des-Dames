public class Plateau {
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
        char[][] plateau = new char[Constantes.TAILLE_TABLEAU][Constantes.TAILLE_TABLEAU];

        for (int ligne = 0; ligne < Constantes.TAILLE_TABLEAU; ligne++) {
            for (int colonne = 0; colonne < Constantes.TAILLE_TABLEAU; colonne++) {
                if ((ligne + colonne) % 2 == 0){
                    plateau[ligne][colonne] = Constantes.CASE_CLAIRE;
                }else{
                    plateau[ligne][colonne] = Constantes.CASE_FONCEE;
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
            for (int colonne = 0; colonne < Constantes.TAILLE_TABLEAU; colonne++) {
                if (plateau[ligne][colonne] == Constantes.CASE_FONCEE) {
                    plateau[ligne][colonne] = 'n';
                }
            }
        }

        for (int ligne = 9; ligne >= 6; ligne--) {
            for (int colonne = 0; colonne < Constantes.TAILLE_TABLEAU; colonne++) {
                if (plateau[ligne][colonne] == Constantes.CASE_FONCEE) {
                    plateau[ligne][colonne] = 'b';
                }
            }
        }
    }
}
