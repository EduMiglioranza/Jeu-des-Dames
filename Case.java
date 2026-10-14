public class Case {

    // Atributs d'une case : 
    // - Private donc les autres class ne peuvent pas modifier directement ses attributs.
    private boolean contientNavirre;
    private boolean caseSelectionne; 
    private boolean tirEffectue;

    public Case(){
        contientNavirre = false;
        caseSelectionne = false;
        tirEffectue = false;
    }

    public void selectionner(){
        caseSelectionne = true;
    }

    public void deselectionnee(){
        caseSelectionne = false;
    }

    public void placerNavire(){
        contientNavirre = true;
    }

    public void recevoirTir(){
        tirEffectue = true;
    }

    public boolean contientNavirre(){
        return contientNavirre;
    }
    
    public boolean estSelectionnee(){
        return caseSelectionne;
    }

    public boolean estTouchee(){
        return contientNavirre && tirEffectue;
    }

}
