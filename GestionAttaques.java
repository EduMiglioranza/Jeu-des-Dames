public class GestionAttaques {

    //  fonction vérifie si la pièce du joueur est diff de lui
    public static boolean EstEnnemi(char joueur, char trouverVal) {
        boolean estEnnemi = false;
        if (joueur == 'B') {
            if (trouverVal== 'N' || trouverVal == 'n') {
                estEnnemi = true;
            }

        } else if (joueur == 'N') {
            if (trouverVal == 'B' || trouverVal == 'b') {
                estEnnemi = true;
            }
        }
        return estEnnemi;
    }

	//vérifie si ennemi et rien derrière pour bouffer
	public static void mangePiece(char[][] plateau, int lJoueur, int cJoueur, int[] direction){

		for (int i = 0; i < 2; i++) {
			Utilitaires.deplacerPiece(plateau, lJoueur, cJoueur, direction[0], direction[1]);
		}
	}



	public static boolean estPossibleManger(char[][] plateau, int lJoueur, int cJoueur, int[] direction){
		
		if(Utilitaires.estDansLePlateau(lJoueur + direction[0], cJoueur + direction[1]) && 
			Utilitaires.estDansLePlateau(lJoueur + direction[0]*2, cJoueur + direction[1]*2)){
				
			if(EstEnnemi(plateau[lJoueur][cJoueur], plateau[lJoueur + direction[0]][cJoueur + direction[1]]) 
                && plateau[lJoueur + direction[0]*2][cJoueur + direction[1]*2] == 'F'){ 
				// Vérifie si la case derrière est libre et renvoie true
				return true;
			}
		}
		return false;
	}




	// if(trouverVal(plateau[][], ligne, colonne,direction[]) == EstEnnemi('B', trouverValCase(plateau[][], ligne, colonne, direction[])))
	//      mangePiece('B', plateau[][], direction[])

}
