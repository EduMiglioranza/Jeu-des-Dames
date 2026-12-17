public class Main {
	public static void main(String[] args) {
		char[][] plateau = Plateau.creerPlateau();
		Plateau.initPlacerPieces(plateau);
		Affichage.ansiAffichage(plateau);

		char j1 = 'N';
		char j2 = 'B';

		DeplacementJoueur.gestionDeplacement(plateau, j1);
		Affichage.ansiAffichage(plateau);

		DeplacementJoueur.gestionDeplacement(plateau, j2);
		Affichage.ansiAffichage(plateau);

//		Affichage.ansiAffichage();
	}



}