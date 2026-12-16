import java.util.List;

public class GestionAttaques {

    //  fonction vérifie si la pièce du joueur est diff de lui
    public static boolean EstEnnemi(char piece, char[][] plateau, int l, int c, int[] direction) {
        boolean estEnnemi = false;
        if (piece == 'b') {
            if (Utilitaires.trouverValCase(plateau, l, c, direction) == 'n') {
                estEnnemi = true;
            }

        } else if (piece == 'n') {
            if (Utilitaires.trouverValCase(plateau, l, c, direction) == 'b') {
                estEnnemi = true;
            }
        }
        return estEnnemi;
    }

	//vérifie si ennemi et rien derrière pour bouffer
	public static void mangePiece(char[][] plateau, int l, int c, int[] direction) {
		int lEnnemi = l + direction[0];
		int cEnnemi = c + direction[1];
		int lArrivee = l + 2 * direction[0];
		int cArrivee = c + 2 * direction[1];

		
		Utilitaires.deplacerPiece(plateau, l, c, lEnnemi, cEnnemi); // le pion prend la place de l'ennemi, le départ devient 'F'
		
		Utilitaires.deplacerPiece(plateau, lEnnemi, cEnnemi, lArrivee, cArrivee); // le pion va derrière, la case de l'ennemi devient 'F'
	}


	public static boolean estPossibleManger(char[][] plateau, int lJoueur, int cJoueur, int[] direction){

		int[] dir = new int[]{direction[0]+1,direction[1]+1};

		if(EstEnnemi(plateau[lJoueur][cJoueur], plateau, lJoueur, cJoueur, direction)
			&& Utilitaires.trouverValCase(plateau, lJoueur, cJoueur, dir) == 'F'){ 
			// Vérifie si la case derrière est libre et renvoie true
			return true;
		}
		return false;
	}


	// if(trouverVal(plateau[][], ligne, colonne,direction[]) == EstEnnemi('B', trouverValCase(plateau[][], ligne, colonne, direction[])))
	//      mangePiece('B', plateau[][], direction[])

	public static void mangeAuto(char[][] plateau, int lJoueur, int cJoueur){
		
		int[] basG = Constantes.BAS_GAUCHE;
		int[] basD = Constantes.BAS_DROITE;
		int[] hautG = Constantes.HAUT_GAUCHE;
		int[] hautD = Constantes.HAUT_DROITE;
		
		//dans le main  : do {mangeAuto} while()
		for (int i = 0; i < 2; i++) {
			
			if(estPossibleManger(plateau, lJoueur, cJoueur, basG) && //si possible de manger que dans la direction bas gauche
				!estPossibleManger(plateau, lJoueur, cJoueur, basD) && 
				!estPossibleManger(plateau, lJoueur, cJoueur, hautD) && 
				!estPossibleManger(plateau, lJoueur, cJoueur, hautG) ){

					mangePiece(plateau, lJoueur, cJoueur, basG);
			
			} else if (estPossibleManger(plateau, lJoueur, cJoueur, basD) && 
				!estPossibleManger(plateau, lJoueur, cJoueur, basG) && 
				!estPossibleManger(plateau, lJoueur, cJoueur, hautD) && 
				!estPossibleManger(plateau, lJoueur, cJoueur, hautG)){

					mangePiece(plateau, lJoueur, cJoueur, basD);
			
			} else if(estPossibleManger(plateau, lJoueur, cJoueur, hautD) &&
				!estPossibleManger(plateau, lJoueur, cJoueur, basD) && 
				!estPossibleManger(plateau, lJoueur, cJoueur, basG) && 
				!estPossibleManger(plateau, lJoueur, cJoueur, hautG)){

					mangePiece(plateau, lJoueur, cJoueur, hautD);
			
			} else if(estPossibleManger(plateau, lJoueur, cJoueur, hautG) &&
				!estPossibleManger(plateau, lJoueur, cJoueur, basD) && 
				!estPossibleManger(plateau, lJoueur, cJoueur, basG) && 
				!estPossibleManger(plateau, lJoueur, cJoueur, hautD)){
					
					mangePiece(plateau, lJoueur, cJoueur, hautG);
			}
			
			else {
				System.out.print("Dans quelle direction souhaitez vous manger ? \nHaut Gauche : HG\nHaut Droit : HD\nBas Gauche : BG\nBas Droit : BD");
				String dir = Constantes.sc.nextLine();
				switch (dir) {
					case "HG":
						
						break;
				
					default:
						break;
				}
			}

			boolean[] dirDispos= new boolean[4];
			List<int[]> liste = Utilitaires.caseLibresAutour(plateau, lJoueur, cJoueur);


			// utiliser fonction qui donne les valeurs cases autour du pion sélectionné
			// for (int j = 0; j < dirDispos.length; j++) {
			// 	if(liste.get(j) != 'F'){

			// 	}
				
			// }


		}


		

	}

	//renvoie la couleur du pion si ça en est un, ou vide sinon
	public static char couleurPion(char[][] plateau, int lJoueur, int cJoueur){
		if(plateau[lJoueur][cJoueur] == 'b' || plateau[lJoueur][cJoueur] == 'n')
			return plateau[lJoueur][cJoueur];
		return ' ';
	}

}
