import java.util.ArrayList;
import java.util.List;

public class GestionAttaques {

    //  fonction vérifie si la pièce du joueur est diff de lui
    public static boolean estEnnemi(char piece, char[][] plateau, int l, int c, int[] direction) {
        char couleur = Character.toLowerCase(piece) ;
		char ennemi = Character.toLowerCase(Utilitaires.trouverValCase(plateau, l, c, direction));

		return (couleur == 'b' && ennemi == 'n') || couleur == 'n' && ennemi == 'b';
    }

	public static boolean estPossibleManger(char[][] plateau, int lJoueur, int cJoueur, int[] direction){

		int[] derriere = new int[]{direction[0]*2,direction[1]*2};

		return estEnnemi(plateau[lJoueur][cJoueur], plateau, lJoueur, cJoueur, direction)
				&& Utilitaires.trouverValCase(plateau, lJoueur, cJoueur, derriere) == Constantes.CASE_FONCEE;
	}

	public static void marquePiece(char[][] plateau, int l, int c){

		if (Character.isLowerCase(plateau[l][c])) {
			plateau[l][c] = 'm';
		}else {
			plateau[l][c] = 'M';
		}
	}

	public static void demarquePiece(char[][] plateau, int l, int c, char ennemi){
		if(plateau[l][c] == 'm'){
			plateau[l][c] = Character.toLowerCase(ennemi);
		}
		else if (plateau[l][c] == 'M'){
			plateau[l][c] = Character.toUpperCase(ennemi);
		}
	}


	public static boolean[] peutDeplacerManger(char[][] plateau, int lJoueur, int cJoueur){

		int[][] dir = Constantes.DIRECTIONS;

		boolean[] alentours = new boolean[4];

		for (int i = 0; i < dir.length; i++) {
			alentours[i] = estPossibleManger(plateau, lJoueur, cJoueur, dir[i]);
		}

		return alentours;
	}

	public static void mangePiece(char[][] plateau, int l, int c, int[] direction) {
		int lEnnemi = l + direction[0];
		int cEnnemi = c + direction[1];
		int lArrivee = l + 2 * direction[0];
		int cArrivee = c + 2 * direction[1];


		Utilitaires.deplacerPiece(plateau, l, c, lEnnemi, cEnnemi); // le pion prend la place de l'ennemi, le départ devient Constantes.CASE_FONCEE

		Utilitaires.deplacerPiece(plateau, lEnnemi, cEnnemi, lArrivee, cArrivee); // le pion va derrière, la case de l'ennemi devient Constantes.CASE_FONCEE

	}


	//1) vérifier alentours
	//2) si vrai ou plusieurs regarder toutes les prises renvoie liste paires coordonnées
	//3) redétecter et continuer
	//4) compteur et comparer pr trouver le plus grd
	//5) si ArrayList<ArrayList<int[]>> prises

//	public static ArrayList<int[]> prises(char[][] plateau, int lJoueur, int cJoueur){
//		boolean[] dirEnnemi = peutDeplacerManger(plateau, lJoueur, cJoueur);
//
////		for (int i = 0; i < dirEnnemi.length; i++) {
////			if(dirEnnemi[i]){
////
////				marquePiece(plateau, lJoueur, cJoueur);
////			}
////			else{
////
////			}
////		}
//
//		for (int i = 0; i < dirEnnemi.length; i++) {
//			while(dirEnnemi[i]){
//				marquePiece(plateau, lJoueur, cJoueur);
//				lJoueur
//			}
////		}
//
//	}

//	public static void mangeAuto(char[][] plateau, int lJoueur, int cJoueur){
//
//		//dans le main  : do {mangeAuto} while()
//		//alentours[0] = basG, 1 : basD, 2 : hautG, 3 : hautD
//		boolean[] alentours = peutDeplacerManger(plateau, lJoueur, cJoueur);
//		List<int[]> direction = new ArrayList<>();
//		int cptTrue = 0;
//
//		for (int i = 0; i < alentours.length; i++) {
//			if(alentours[i]) {
//				if(i == 0){
//					direction.add(Constantes.BAS_GAUCHE);
//					cptTrue++;
//				} else if(i == 1) {
//					direction.add(Constantes.BAS_DROITE);
//					cptTrue++;
//				}else if(i == 2) {
//					direction.add(Constantes.HAUT_GAUCHE);
//					cptTrue++;
//				}else {
//					direction.add(Constantes.HAUT_DROITE);
//					cptTrue++;
//				}
//			}
//		}
//		if(cptTrue > 1) {
//			System.out.print("Plusieurs possibilités pour manger : ");
//			for (int j = 0; j < direction.size(); j++) {
//
//				System.out.println();
//			}
//		} else
//			mangePiece(plateau, lJoueur, cJoueur, direction.get(0));
//
//
//
//		System.out.println("\nBas Gauche : 0 - Bas Droit : 1 - Haut Gauche : 2 - Haut Droit : 3");
//
//		int choix = Utilitaires.saisieEntier(0, 3);
//
//
//		switch (choix){
//			case 0 :
//				if(estPossibleManger(plateau, lJoueur, cJoueur, Constantes.BAS_GAUCHE)){
//					mangePiece(plateau, lJoueur, cJoueur, Constantes.BAS_GAUCHE);
//				}
//				break;
//			case 1 :
//				if(estPossibleManger(plateau, lJoueur, cJoueur, Constantes.BAS_DROITE)){
//					mangePiece(plateau, lJoueur, cJoueur, Constantes.BAS_DROITE);
//				}
//				break;
//			case 2:
//				if(estPossibleManger(plateau, lJoueur, cJoueur, Constantes.HAUT_GAUCHE)){
//					mangePiece(plateau, lJoueur, cJoueur, Constantes.HAUT_GAUCHE);
//				}
//				break;
//			case 3 :
//				if(estPossibleManger(plateau, lJoueur, cJoueur, Constantes.HAUT_DROITE)){
//					mangePiece(plateau, lJoueur, cJoueur, Constantes.HAUT_DROITE);
//				}
//				break;
//		}
//
//	}
//
//
//
////	//renvoie la couleur du pion si ça en est un, ou vide sinon
////	public static char couleurPion(char[][] plateau, int lJoueur, int cJoueur){
////		if(plateau[lJoueur][cJoueur] != Constantes.CASE_FONCEE)
////			return Character.toLowerCase(plateau[lJoueur][cJoueur]);
////		return ' ';
////	}
//
//
//	//marquer la piece plutot que la manger
	
//	// Vérifie si la case derrière est libre et renvoie true
//
}
