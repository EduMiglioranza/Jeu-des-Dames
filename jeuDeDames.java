
class jeuDeDames {
    static final int TAILLETABLEAU= 10;

    public static void main(String[] args) {
       char[][] plateau = creerPlateau();
       initPlacerPieces(plateau);
       afficherPlateau(plateau);
    }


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
    public static char[][] creerPlateau(){
       char[][] plateau = new char[TAILLETABLEAU][TAILLETABLEAU];
       for (int i = 0; i < TAILLETABLEAU; i++) {
          for (int j = 0; j < TAILLETABLEAU; j++) {
             if (i % 2 == 0){
                if(j % 2 == 0){
                   plateau[i][j] = 'C';
                }
                else{
                   plateau[i][j] = 'F';
                }
             }
             else {
                if (j % 2 != 0){
                   plateau[i][j] = 'C';
                }
                else{
                   plateau[i][j] = 'F';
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
    * Remplace les cases foncées par les caractères suivants :
    * - 'N' pour les pièces noires, sur les quatre premières lignes.
    * - 'B' pour les pièces blanches, sur les quatre dernières lignes.
    *
    * Les cases claires restent inchangées.
    *
    * @param plateau le tableau représentant le damier à initialiser.
    */
    public static void initPlacerPieces(char[][] plateau){
       for (int i = 0; i < 4; i++) {
          for (int j = 0; j < TAILLETABLEAU; j++) {
             if (plateau[i][j] == 'F'){
                plateau[i][j] = 'N';
             }
          }
       }

       for (int k = 9; k >= 6; k--) {
          for (int n = 0; n < TAILLETABLEAU; n++) {
             if (plateau[k][n] == 'F'){
                plateau[k][n] = 'B';
             }
          }
       }
    }

   /**
    * Affiche le plateau de jeu dans la console avec des repères
    * horizontaux et verticaux allant de 'a' à 'j' et de 1 à 10.
    *
    * Convertit les caractères du tableau en symboles d'affichage :
    * - 'C' représente une case claire et est affiché comme un espace.
    * - 'F' représente une case foncée et est affiché comme un tiret.
    * - 'N' représente une pièce noire et est affiché comme '○'.
    * - 'B' représente une pièce blanche et est affiché comme '●'.
    *
    * @param plateau le tableau représentant le damier à afficher.
    */
    public static void afficherPlateau(char[][] plateau){
       System.out.println("\ta\tb\tc\td\te\tf\tg\th\ti\tj\t");
       System.out.println("  ┌────────────────────────────────────────┐");
       for (int i = 0; i < TAILLETABLEAU; i++){
          if (i+1 == 10){
             System.out.print((i+1) + "| ");
          }
          else {
             System.out.print((i + 1) + " | ");
          }
          for (int j = 0; j < TAILLETABLEAU; j++) {
             if (plateau[i][j] == 'F') {
                System.out.print("-");
             } else if (plateau[i][j] == 'B') {
                System.out.print("●");
             } else if (plateau[i][j] == 'N') {
                System.out.print("○");
             }else {
                System.out.print(" ");
             }

             if (j != 9){
                System.out.print("\t");
             }
             else {
                System.out.print("  ");
             }
          }
          System.out.println("| " + (i+1));
       }

       System.out.println("  └────────────────────────────────────────┘");
       System.out.println("\ta\tb\tc\td\te\tf\tg\th\ti\tj\t");
    }
}