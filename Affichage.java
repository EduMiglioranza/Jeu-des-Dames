public class Affichage {

	public static final String RESET = "\u001B[0m";
	public static final String CLEAR_TERM = "\u001B[2J";
	public static final String CURSOR_START = "\u001B[H";
	public static final String FOND_NOIR = "\u001B[40m";
	public static final String FOND_BLANC = "\u001B[47m";

	public static final String NOIR = "\u001B[30m";
	public static final String ROUGE = "\u001B[31m";
	public static final String VERT = "\u001B[32m";
	public static final String JAUNE = "\u001B[33m";
	public static final String BLEU = "\u001B[34m";
	public static final String MAGENTA = "\u001B[35m";
	public static final String CIAN = "\u001B[36m";
	public static final String BLANC = "\u001B[37m";


	public static void ansiAffichage (char[][]plateau){

		System.out.println("   1  2  3  4  5  6  7  8  9  10 ");

		for (int l = 0; l < Constantes.TAILLE_TABLEAU; l++) {

			if (l+1 > 9){
				System.out.print("10");
			}else{
				System.out.print((l+1)+" ");
			}

			for (int c = 0; c < Constantes.TAILLE_TABLEAU; c++) {
				if (plateau[l][c] == 'C') {
					System.out.print(FOND_BLANC+"   "+RESET);
				} else if(plateau[l][c] == 'F') {
					System.out.print(FOND_NOIR+"   "+RESET);
				} else if (plateau[l][c] == 'b'){
					System.out.print(BLANC+FOND_NOIR+" ● "+RESET);
				} else if (plateau[l][c] == 'n') {
					System.out.print(ROUGE+FOND_NOIR+" ● "+RESET);
				} else if (plateau[l][c] == 'B') {
					System.out.print(BLANC+FOND_NOIR+" ◆ "+RESET);
				} else {
					System.out.print(ROUGE+FOND_NOIR+" ◆ "+RESET);
				}
			}

			System.out.print(" "+(l+1));

			System.out.println();
		}
		System.out.println("   1  2  3  4  5  6  7  8  9  10 ");
		System.out.flush();
	}
}