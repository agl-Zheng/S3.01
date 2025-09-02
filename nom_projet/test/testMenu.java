package nom_projet.test;

import nom_projet.src.Map;
import nom_projet.src.Menu;
import java.io.IOException;

public class testMenu {
    
public static void main(String[] args) {

    Map m = new Map(1,1);
    
    Menu m1 = new Menu("Principal", "Que voulez-vous faire?", new String[]{"Construire", "Detruire"}, m);
    Menu m2 = new Menu("Construire", "Que voulez-vous construire?", new String[]{"Maison", "Usine"}, m);
    
    //Affichage

    System.out.println(m1);
    System.out.println(m2);
    
    try{System.out.println(m1.inputValidation());}
    catch(IOException e){System.err.println(e.getStackTrace());};
    }

}
