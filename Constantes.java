import java.util.Scanner;

public class Constantes {
    public static final int TAILLE_TABLEAU = 10;
    public static final int[][] DIRECTIONS = {Constantes.BAS_GAUCHE,Constantes.BAS_DROITE, Constantes.HAUT_GAUCHE, Constantes.HAUT_DROITE};

    public static final int[] HAUT_DROITE = {-1, 1};
    public static final int[] HAUT_GAUCHE = {-1, -1};
    public static final int[] BAS_DROITE  = {1, 1};
    public static final int[] BAS_GAUCHE  = {1, -1};
    
    public static final char CASE_CLAIRE = 'C';
    public static final char CASE_FONCEE = 'F';

    public static final Scanner sc = new Scanner(System.in);
}
