
class jeuDeDames {
    static final int TAILLETABLEAU= 10;

    public static void main(String[] args) {
       char[][] plateau = creerPlateau();
       initPlacerPieces(plateau);
       afficherPlateau(plateau);
    }
    //initialisation jeu avec C et F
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

    //initialisation des pièces avec B et N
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