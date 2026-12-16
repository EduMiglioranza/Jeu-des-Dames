import java.util.ArrayList;
import java.util.List;

public class TourJoueur {

    public static void GestionDeplacement(char[][] plateau, char joueur) {

		int ligne = 0;
		int colonne = 0;
		boolean valide;
		List<int[]> listeDesCasesDispo = new ArrayList<>();

		do {
			System.out.println("Selectionnez un pion : ");

			System.out.print("Entrez la valeur de la ligne : ");
			ligne = Utilitaires.saisieCoordonnees();

			System.out.print("Entrez la valeur de la colonne : ");
			colonne = Utilitaires.saisieCoordonnees();

			listeDesCasesDispo = Utilitaires.caseLibresAutour(plateau,ligne,colonne);

			valide =  Utilitaires.estDansLePlateau(ligne, colonne) && Utilitaires.estLeBonJoueur(plateau, joueur, ligne, colonne)
					&& Utilitaires.deplacementPossible(listeDesCasesDispo);

			if (!valide) {
				System.out.println("Sélectionnez une piece que vous pouvez jouer !");
			}

		} while (!valide);


		int choix = 0;
		List<int[]> listeDeDirections;

		if (listeDesCasesDispo.size() == 4){
		
			System.out.println("Selectionnez une direction :" +
					"\n1 - Haut Droite" +
					"\n2 - Haut Gauche" +
					"\n3 - Bas Droite" +
					"\n4 - Bas Gauche");
			do {
				System.out.print("\nVotre choix : ");
				choix = Constantes.sc.nextInt();
			}while (choix < 1 || choix > 4);

			switch (choix) {

				case 1:
					Utilitaires.deplacerPiece(plateau, ligne, colonne,
							ligne + Constantes.HAUT_DROITE[0], colonne + Constantes.HAUT_DROITE[1]);
					break;
				case 2:
					Utilitaires.deplacerPiece(plateau, ligne, colonne,
							ligne + Constantes.HAUT_GAUCHE[0], colonne + Constantes.HAUT_GAUCHE[1]);
					break;
				case 3:
					Utilitaires.deplacerPiece(plateau, ligne, colonne,
							ligne + Constantes.BAS_DROITE[0], colonne + Constantes.BAS_DROITE[1]);
					break;
				case 4:
					Utilitaires.deplacerPiece(plateau, ligne, colonne,
							ligne + Constantes.BAS_GAUCHE[0], colonne + Constantes.BAS_GAUCHE[1]);
					break;
			}

		} else if (listeDesCasesDispo.size() == 3){
			listeDeDirections = new ArrayList<>();
		
			System.out.println("Selectionnez une direction :");
		
			for (int i = 0; i < listeDesCasesDispo.size(); i++) {
				if(listeDesCasesDispo.get(i)[0] == -1 && listeDesCasesDispo.get(i)[1] == 1){
						listeDeDirections.add(Constantes.HAUT_DROITE);
						System.out.println(i + " Haut Droite");
				}
				else if(listeDesCasesDispo.get(i)[0] == -1 && listeDesCasesDispo.get(i)[1] == -1){
					listeDeDirections.add(Constantes.HAUT_GAUCHE);
					System.out.println(i + " Haut Gauche");
				}
				else if(listeDesCasesDispo.get(i)[0] == 1 && listeDesCasesDispo.get(i)[1] == 1){
					listeDeDirections.add(Constantes.BAS_DROITE);
					System.out.println(i + " Bas Droite");
				}
				else{
					listeDeDirections.add(Constantes.BAS_GAUCHE);
					System.out.println(i + " Bas Droite");
				}
			}

			do{
				System.out.println("Votre choix : ");
				choix = Constantes.sc.nextInt();
			}while (choix < 1 || choix > 3);
		
			switch (choix) {

				case 1: 
					Utilitaires.deplacerPiece(plateau, ligne, colonne, ligne + listeDeDirections.get(0)[0], 
						colonne + listeDeDirections.get(0)[1]);
					break;

				case 2: 
					Utilitaires.deplacerPiece(plateau, ligne, colonne, ligne + listeDeDirections.get(1)[0], 
						colonne+listeDeDirections.get(1)[1]);
					break;

				case 3: 
					Utilitaires.deplacerPiece(plateau, ligne, colonne, ligne + listeDeDirections.get(2)[0], 
						colonne + listeDeDirections.get(2)[1]);
					break;
			}

		} else if (listeDesCasesDispo.size() == 2) {	
			listeDeDirections = new ArrayList<>();
		
			System.out.println("Selectionnez une direction :");
		
			for (int i = 0; i < listeDesCasesDispo.size(); i++) {
				
				if(listeDesCasesDispo.get(i)[0] == -1 && listeDesCasesDispo.get(i)[1] == 1){
						listeDeDirections.add(Constantes.HAUT_DROITE);
						System.out.println(i + " Haut Droite");
				}
				else if(listeDesCasesDispo.get(i)[0] == -1 && listeDesCasesDispo.get(i)[1] == -1){
					listeDeDirections.add(Constantes.HAUT_GAUCHE);
					System.out.println(i + " Haut Gauche");
				}
				else if(listeDesCasesDispo.get(i)[0] == 1 && listeDesCasesDispo.get(i)[1] == 1){
					listeDeDirections.add(Constantes.BAS_DROITE);
					System.out.println(i + " Bas Droite");
				}
				else{
					listeDeDirections.add(Constantes.BAS_GAUCHE);
					System.out.println(i + " Bas Gauche");
				}
			}
			
			do{
				System.out.println("Votre choix : ");
				choix = Constantes.sc.nextInt();
			}while (choix < 1 || choix > 3);
		
			switch (choix) {
				case 1: 
					Utilitaires.deplacerPiece(plateau, ligne, colonne, ligne + listeDeDirections.get(0)[0], 
						colonne + listeDeDirections.get(0)[1]);
					break;
				case 2: 
					Utilitaires.deplacerPiece(plateau, ligne, colonne, ligne + listeDeDirections.get(1)[0], 
						colonne + listeDeDirections.get(1)[1]);
					break;
			}
		
		} else {
			Utilitaires.deplacerPiece(plateau, ligne, colonne, ligne + listeDesCasesDispo.get(0)[0], 
				colonne + listeDesCasesDispo.get(0)[1]);
		} 
				
	}
}
