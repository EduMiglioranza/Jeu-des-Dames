public class Jeu {

	public static void menu () {
		System.out.println(Affichage.CLEAR_TERM);
		System.out.println(Affichage.CURSOR_START);

		System.out.println();
		System.out.println(Affichage.VERT+"\u001B[1;10H"+"JEU DE DAMES"+Affichage.RESET);
		System.out.println("\n\n");
		System.out.println(Affichage.CIAN+"1 - Jouer"+Affichage.RESET);
		System.out.println(Affichage.CIAN+"2 - Quitter"+Affichage.RESET);

		int choix = 0;

		while (choix != 2){

			do {
				System.out.print("Choix : ");
			}while (choix < 1 || choix > 2);

			switch (choix){
				case 1 :
					play();
					break;

				case 2 :
					break;
			}
		}


	}

	// public static void play(){
	// 	char[][] plateau = Plateau.creerPlateau();
	// 	Plateau.initPlacerPieces(plateau);

	// }

	// public static boolean conditionVictoire (){
	// 	boolean gagne = false;

		

	// 	return gagne;
	// }

	// public static boolean plusDePions (char[][]plateau, char Joueur){
	// 	boolean perdu = false;

	// 	for (int i = 0; i < ; i++) {

	// 	}

	// 	return perdu;
	// }
}
