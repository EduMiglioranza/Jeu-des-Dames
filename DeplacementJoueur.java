import java.util.List;

public class DeplacementJoueur {

    public static void gestionDeplacement(char[][] plateau, char joueur) {

		int ligne = 0;
		int colonne = 0;
		boolean valide;
		List<int[]> listeCasesDispo;

		do {
			System.out.println("Selectionnez un pion : ");

			System.out.print("Entrez la valeur de la ligne : ");
			ligne = Utilitaires.saisieEntier(1, 10)-1;

			System.out.print("Entrez la valeur de la colonne : ");
			colonne = Utilitaires.saisieEntier(1, 10)-1;

			listeCasesDispo = Utilitaires.caseLibresAutour(plateau,ligne,colonne);

			valide =  Utilitaires.estLeBonJoueur(plateau, joueur, ligne, colonne)
					&& Utilitaires.deplacementPossible(listeCasesDispo);

			if (!valide) {
				System.out.println("Sélectionnez une piece que vous pouvez jouer !");
			}

		} while (!valide);


		int choix = 0;

		System.out.println("Directions disponibles :");
		for (int i = 0; i < listeCasesDispo.size(); i++) {
			System.out.println( i+1 + " " + Utilitaires.nomDirection(listeCasesDispo.get(i)));
		}

		if (listeCasesDispo.size() > 1) {

			System.out.println("Selectionnez une direction : ");
			choix = Utilitaires.saisieEntier(1, listeCasesDispo.size()) - 1;
			
		} 

		Utilitaires.deplacerPiece(plateau, ligne, colonne, 
				listeCasesDispo.get(choix)[2], listeCasesDispo.get(choix)[3]);
				
	}
}
