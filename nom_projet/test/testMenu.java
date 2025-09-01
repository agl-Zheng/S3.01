package nom_projet.test;
import nom_projet.src.Menu;

import java.io.IOError;
import java.io.IOException;

public class testMenu {
    
public static void main(String[] args) {
    
    Menu m1 = new Menu("Principal", "Que voulez-vous faire?", new String[]{"Construire", "Detruire"});
    Menu m2 = new Menu("Construire", "Que voulez-vous construire?", new String[]{"Maison", "Usine"});
    
    //Affichage

    System.out.println(m1);
    System.out.println(m2);
    
    try{System.out.println(m1.inputValidation());}
    catch(IOException e){System.err.println(e.getStackTrace());};
    }

}
