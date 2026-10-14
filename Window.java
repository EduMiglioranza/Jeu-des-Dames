// Import de swing frameworkd d'interface graphique
import javax.swing.*;

public class Window {

    public void createWindow(){

        // Cree une nouvelle Fenetre "Bataille Navale". 
           JFrame window = new JFrame("Bataille Navale");
   
           // Crée un contenair menu qui vas contenir le titre et les boutons.
           JPanel menu = new JPanel();
   
           //Composant qui affiche du texte. JLabel -> txt ou img.
           //SwingVonstants.CENTER -> centre horizontalement le texte.
           JLabel message = new JLabel("Bienvenu dans la Bataille Navale", SwingConstants.CENTER);
   
           // Crée des boutons interactifs
           JButton commencer = new JButton("Commencer");
           JButton quitter = new JButton("Quitter");
   
           window.add(menu);
   
           // Ajoute le message crée à la fenêtre.
           menu.add(message);
   
           // Ajoute les boutons à la fenêtre.
           menu.add(commencer);
           menu.add(quitter);
   
           // Definit la taille em pixels. (largeur, hauteur)
           window.setSize(800,500);
   
           // Definit le comportement lorsque l'utilisateur clique sur la croix pour fermer la fenêtre.
           // Donc ici quand on ferme la fenêtre on termine le programme. 
           window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   
           // Centre la fenêtre sur l'écran
           // null veut dire qu'il ne choisi pas une autre fenêtre comme reference.
           window.setLocationRelativeTo(null);
   
           //Rend la fenêtre visible à l'écran
           window.setVisible(true);
    }

}
