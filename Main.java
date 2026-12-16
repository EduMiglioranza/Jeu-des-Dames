public class Main {
	public static void main(String[] args) {
		char[][] plateau = Plateau.creerPlateau();
		Plateau.initPlacerPieces(plateau);
		Affichage.afficherPlateau(plateau);

		char j1 = 'N';
		char j2 = 'B';
		
		DeplacementJoueur.gestionDeplacement(plateau, j1);
		Affichage.afficherPlateau(plateau);

		DeplacementJoueur.gestionDeplacement(plateau, j2);
		Affichage.afficherPlateau(plateau);
	}

}