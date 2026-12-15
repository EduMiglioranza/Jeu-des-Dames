public class Affichage {

	static final int TAILLETABLEAU = 10;

	/**
	 * Affiche le plateau de jeu dans la console avec des repères
	 * horizontaux et verticaux allant de 1 à 10.
	 *
	 * @param plateau le tableau représentant le damier à afficher.
	 */
	public static void afficherPlateau(char[][] plateau) {
		System.out.println("\t1\t2\t3\t4\t5\t6\t7\t8\t9\t10\t");
		System.out.println("  ┌────────────────────────────────────────┐");

		for (int ligne = 0; ligne < TAILLETABLEAU; ligne++) {
			if (ligne + 1 == 10) {
				System.out.print((ligne + 1) + "| ");
			} else {
				System.out.print((ligne + 1) + " | ");
			}

			for (int colonne = 0; colonne < TAILLETABLEAU; colonne++) {
				if (plateau[ligne][colonne] == 'F') {
					System.out.print("-");
				} else if (plateau[ligne][colonne] == 'b') {
					System.out.print("●");
				} else if (plateau[ligne][colonne] == 'n') {
					System.out.print("○");
				} else if (plateau[ligne][colonne] == 'B') {
					System.out.print("◆");
				} else if (plateau[ligne][colonne] == 'N') {
					System.out.print("◇");
				} else {
					System.out.print(" ");
				}

				if (colonne != 9) {
					System.out.print("\t");
				} else {
					System.out.print("  ");
				}
			}

			System.out.println("| " + (ligne + 1));
		}

		System.out.println("  └────────────────────────────────────────┘");
		System.out.println("\t1\t2\t3\t4\t5\t6\t7\t8\t9\t10\t");
	}
}
