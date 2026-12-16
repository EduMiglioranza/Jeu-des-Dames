import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
static final int TAILLETABLEAU = 10;
static final int[] HAUT_DROITE = {-1,1};
static final int[] HAUT_GAUCHE = {-1,-1};
static final int[] BAS_DROITE = {1,1};
static final int[] BAS_GAUCHE = {1,-1};
static Scanner sc = new Scanner(System.in);

public static void main(String[] args) {
	char[][] plateau = creerPlateau();
	initPlacerPieces(plateau);
	Affichage.afficherPlateau(plateau);

}

//===== Création plateau initial =====

/**
 * Crée et initialise un tableau de caractères à deux dimensions
 * de taille 10x10 représentant un damier.
 *
 * Alterne les cases claires et foncées selon leur position :
 * - 'C' représente une case claire.
 * - 'F' représente une case foncée.
 *
 * @return un tableau de caractères de taille 10x10 représentant le plateau.
 */
public static char[][] creerPlateau() {
	char[][] plateau = new char[TAILLETABLEAU][TAILLETABLEAU];

	for (int ligne = 0; ligne < TAILLETABLEAU; ligne++) {
		for (int colonne = 0; colonne < TAILLETABLEAU; colonne++) {
			if ((ligne + colonne) % 2 == 0){
				plateau[ligne][colonne] = 'C';
			}else{
				plateau[ligne][colonne] = 'F';
			}
		}
	}

	return plateau;
}

/**
 * Place les pièces sur le plateau en modifiant directement
 * les quatre premières et les quatre dernières lignes.
 *
 * @param plateau le tableau représentant le damier à initialiser.
 */
public static void initPlacerPieces(char[][] plateau) {
	for (int ligne = 0; ligne < 4; ligne++) {
		for (int colonne = 0; colonne < TAILLETABLEAU; colonne++) {
			if (plateau[ligne][colonne] == 'F') {
				plateau[ligne][colonne] = 'n';
			}
		}
	}

	for (int ligne = 9; ligne >= 6; ligne--) {
		for (int colonne = 0; colonne < TAILLETABLEAU; colonne++) {
			if (plateau[ligne][colonne] == 'F') {
				plateau[ligne][colonne] = 'b';
			}
		}
	}
}


//===== Fonctions Utilitaires =====

public static int saisieCoordonnees() {
	int valeur = 0;
	boolean valide = false;

	while (!valide) {
		if (sc.hasNextInt()) {
			valeur = sc.nextInt();
			if (valeur >= 1 && valeur <= 10) {
				valide = true;
			}else{
				System.out.println("Valeur invalide, entrez un nombre entre 1 et 10 : ");
			}
		}else{
			sc.next();
			System.out.println("Ce n'est pas un nombre, réessayez : ");
		}
	}

	return valeur-1;
}

public static boolean estDansLePlateau(int ligne, int colonne) {
	return ligne <= 9 && ligne >= 0
			&& colonne <= 9 && colonne >= 0;
}

public static boolean estLeBonJoueur(char[][] plateau, char joueur, int ligne, int colonne) {

	if (joueur == 'B' && (plateau[ligne][colonne] == 'B' || plateau[ligne][colonne] == 'b')) {
		return true;

	} else if (joueur == 'N' && (plateau[ligne][colonne] == 'N' || plateau[ligne][colonne] == 'n')) {
		return true;

	} else {
		return false;
	}
}

public static char trouverValCase(char[][] plateau, int ligne, int colonne, int[]direction){

	if(estDansLePlateau(ligne + direction[0] ,colonne + direction[1])){
		return plateau[ligne + direction[0]][colonne + direction[1]];
	}

	return 'V'; //vide inexistant
}


public static List<int[]> caseLibresAutour(char[][] plateau, int ligne, int colonne) {

	char piece = plateau[ligne][colonne];
	List<int[]> listeDesCasePossibles = new ArrayList<>();
	
	if (Character.isLowerCase(piece)) {
		if (piece == 'b') {

			if (trouverValCase(plateau, ligne, colonne, HAUT_DROITE) == 'F') {
				listeDesCasePossibles.add(new int[]{HAUT_DROITE[0], HAUT_DROITE[1], 
					ligne + HAUT_DROITE[0], colonne + HAUT_DROITE[1]});
			}

			if (trouverValCase(plateau, ligne, colonne, HAUT_GAUCHE) == 'F') {
				listeDesCasePossibles.add(new int[]{HAUT_GAUCHE[0], HAUT_GAUCHE[1], 
					ligne + HAUT_GAUCHE[0], colonne + HAUT_GAUCHE[1]});
			}

		} else {

			if (trouverValCase(plateau, ligne, colonne, BAS_DROITE) == 'F') {
				listeDesCasePossibles.add(new int[]{BAS_DROITE[0], BAS_DROITE[1], 
					ligne + BAS_DROITE[0], colonne + BAS_DROITE[1]});
			}
			if (trouverValCase(plateau, ligne, colonne, BAS_GAUCHE) == 'F') {
				listeDesCasePossibles.add(new int[]{BAS_GAUCHE[0], BAS_GAUCHE[1], 
					ligne + BAS_GAUCHE[0], colonne + BAS_GAUCHE[1]});
			}

		}

	} else {

		if (trouverValCase(plateau, ligne, colonne, HAUT_DROITE) == 'F') {
			listeDesCasePossibles.add(new int[]{HAUT_DROITE[0], HAUT_DROITE[1], 
				ligne + HAUT_DROITE[0], colonne + HAUT_DROITE[1]});
		}

		if (trouverValCase(plateau, ligne, colonne, HAUT_GAUCHE) == 'F') {
			listeDesCasePossibles.add(new int[]{HAUT_GAUCHE[0], HAUT_GAUCHE[1], 
				ligne + HAUT_GAUCHE[0], colonne + HAUT_GAUCHE[1]});
		}

		if (trouverValCase(plateau, ligne, colonne, BAS_DROITE) == 'F') {
			listeDesCasePossibles.add(new int[]{BAS_DROITE[0], BAS_DROITE[1], 
				ligne + BAS_DROITE[0], colonne + BAS_DROITE[1]});
		}

		if (trouverValCase(plateau, ligne, colonne, BAS_GAUCHE) == 'F') {
			listeDesCasePossibles.add(new int[]{BAS_GAUCHE[0], BAS_GAUCHE[1], 
				ligne + BAS_GAUCHE[0], colonne + BAS_GAUCHE[1]});
		}

	}

	return listeDesCasePossibles;
}

public static boolean deplacementPossible(List<int[]> listeDesCasesDispo) {

	return !listeDesCasesDispo.isEmpty();
}


//-- Deplacer piece --\\

public static void deplacerPiece(char[][] plateau, int departligne, int departColonne, int arriveLigne, int arriveColonne){

	char pivot = plateau[departligne][departColonne];

	plateau[departligne][departColonne] = 'F';
	plateau[arriveLigne][arriveColonne] = pivot;
}


//-- Gestion du déplacement des pièces --\\
public static void GestionDeplacement(char[][] plateau, char joueur) {

	int ligne = 0;
	int colonne = 0;
	boolean valide;
	List<int[]> listeDesCasesDispo = new ArrayList<>();

	do {
		System.out.println("Selectionnez un pion : ");

		System.out.print("Entrez la valeur de la ligne : ");
		ligne = saisieCoordonnees();

		System.out.print("Entrez la valeur de la colonne : ");
		colonne = saisieCoordonnees();

		listeDesCasesDispo = caseLibresAutour(plateau,ligne,colonne);

		valide =  estDansLePlateau(ligne, colonne) && estLeBonJoueur(plateau, joueur, ligne, colonne)
				&& deplacementPossible(listeDesCasesDispo);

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
			choix = sc.nextInt();
		}while (choix < 1 || choix > 4);

		switch (choix) {

			case 1:
				deplacerPiece(plateau, ligne, colonne,
						ligne + HAUT_DROITE[0], colonne + HAUT_DROITE[1]);
				break;
			case 2:
				deplacerPiece(plateau, ligne, colonne,
						ligne + HAUT_GAUCHE[0], colonne + HAUT_GAUCHE[1]);
				break;
			case 3:
				deplacerPiece(plateau, ligne, colonne,
						ligne + BAS_DROITE[0], colonne + BAS_DROITE[1]);
				break;
			case 4:
				deplacerPiece(plateau, ligne, colonne,
						ligne + BAS_GAUCHE[0], colonne + BAS_GAUCHE[1]);
				break;
		}

	} else if (listeDesCasesDispo.size() == 3){
		listeDeDirections = new ArrayList<>();
	
		System.out.println("Selectionnez une direction :");
	
		for (int i = 0; i < listeDesCasesDispo.size(); i++) {
			if(listeDesCasesDispo.get(i)[0] == -1 && listeDesCasesDispo.get(i)[1] == 1){
					listeDeDirections.add(HAUT_DROITE);
					System.out.println(i + " Haut Droite");
			}
			else if(listeDesCasesDispo.get(i)[0] == -1 && listeDesCasesDispo.get(i)[1] == -1){
				listeDeDirections.add(HAUT_GAUCHE);
				System.out.println(i + " Haut Gauche");
			}
			else if(listeDesCasesDispo.get(i)[0] == 1 && listeDesCasesDispo.get(i)[1] == 1){
				listeDeDirections.add(BAS_DROITE);
				System.out.println(i + " Bas Droite");
			}
			else{
				listeDeDirections.add(BAS_GAUCHE);
				System.out.println(i + " Bas Droite");
			}
		}

		do{
			System.out.println("Votre choix : ");
			choix = sc.nextInt();
		}while (choix < 1 || choix > 3);
	
		switch (choix) {

			case 1: 
				deplacerPiece(plateau, ligne, colonne, ligne + listeDeDirections.get(0)[0], 
					colonne + listeDeDirections.get(0)[1]);
				break;

			case 2: 
				deplacerPiece(plateau, ligne, colonne, ligne + listeDeDirections.get(1)[0], 
					colonne+listeDeDirections.get(1)[1]);
				break;

			case 3: 
				deplacerPiece(plateau, ligne, colonne, ligne + listeDeDirections.get(2)[0], 
					colonne + listeDeDirections.get(2)[1]);
				break;
		}

	} else if (listeDesCasesDispo.size() == 2) {	
		listeDeDirections = new ArrayList<>();
	
		System.out.println("Selectionnez une direction :");
	
		for (int i = 0; i < listeDesCasesDispo.size(); i++) {
			
			if(listeDesCasesDispo.get(i)[0] == -1 && listeDesCasesDispo.get(i)[1] == 1){
					listeDeDirections.add(HAUT_DROITE);
					System.out.println(i + " Haut Droite");
			}
			else if(listeDesCasesDispo.get(i)[0] == -1 && listeDesCasesDispo.get(i)[1] == -1){
				listeDeDirections.add(HAUT_GAUCHE);
				System.out.println(i + " Haut Gauche");
			}
			else if(listeDesCasesDispo.get(i)[0] == 1 && listeDesCasesDispo.get(i)[1] == 1){
				listeDeDirections.add(BAS_DROITE);
				System.out.println(i + " Bas Droite");
			}
			else{
				listeDeDirections.add(BAS_GAUCHE);
				System.out.println(i + " Bas Gauche");
			}
		}
		
		do{
			System.out.println("Votre choix : ");
			choix = sc.nextInt();
		}while (choix < 1 || choix > 3);
	
		switch (choix) {
			case 1: 
				deplacerPiece(plateau, ligne, colonne, ligne + listeDeDirections.get(0)[0], 
					colonne + listeDeDirections.get(0)[1]);
				break;
			case 2: 
				deplacerPiece(plateau, ligne, colonne, ligne + listeDeDirections.get(1)[0], 
					colonne + listeDeDirections.get(1)[1]);
				break;
		}
	
	} else {
		deplacerPiece(plateau, ligne, colonne, ligne + listeDesCasesDispo.get(0)[0], 
			colonne + listeDesCasesDispo.get(0)[1]);
	} 
			
}




//===== Règles de mouvements (en cours de développement) =====

//vérifie si ennemi et rien derrière pour bouffer
public static void mangePiece(char[][] plateau, int lJoueur, int cJoueur, int[] direction){

	for (int i = 0; i < 2; i++) {
		deplacerPiece(plateau, lJoueur, cJoueur, direction[0], direction[1]);
	}
}



public static boolean estPossibleManger(char[][] plateau, int lJoueur, int cJoueur, int[] direction){
	
	if(estDansLePlateau(lJoueur + direction[0], cJoueur + direction[1]) && estDansLePlateau(lJoueur + direction[0]*2, cJoueur + direction[1]*2)){
		if(EstEnnemi(plateau[lJoueur][cJoueur], plateau[lJoueur + direction[0]][cJoueur + direction[1]]) && plateau[lJoueur + direction[0]*2][cJoueur + direction[1]*2] == 'F'){ 
			// Vérifie si la case derrière est libre et renvoie true
			return true;
		}
	}
	return false;
}




// if(trouverVal(plateau[][], ligne, colonne,direction[]) == EstEnnemi('B', trouverValCase(plateau[][], ligne, colonne, direction[])))
//      mangePiece('B', plateau[][], direction[])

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
}