public class Grid {

    public Grid() {

        // On définit grid comme um tableau de 10x10 composé d'objets cases.        
        Case[][] grid = new Case[10][10];
    
        for(int ligne = 0; ligne < grid.length; ligne++){
            for (int colonne = 0; colonne < grid[ligne].length; colonne++){
                grid[ligne][colonne] = new Case();
            }
        }

        
    }
    


}
