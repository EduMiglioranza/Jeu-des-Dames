public class Main {
	public static void main(String[] args) {
		char[][] plateau = Plateau.creerPlateau();
		Plateau.initPlacerPieces(plateau);
		Affichage.afficherPlateau(plateau);
	}

}