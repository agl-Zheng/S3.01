package nom_projet.test;

import nom_projet.src.Joueur;
import nom_projet.src.Map;
import nom_projet.src.Menu;
import java.io.IOException;
import java.rmi.NotBoundException;

public class testMenu {
    
public static void main(String[] args) {

    Map m = new Map(10,10);
    Joueur j = new Joueur("");
    Menu m1 = new Menu("Principal", "Que voulez-vous faire?", new String[]{"Construire", "Detruire"}, m);
    
    //Affichage
    while(true){
        System.out.println(m);
        System.out.println(m1);
        try{m1.calls(j);}
        
        catch(IOException e){System.err.println(e.getStackTrace());}
        catch(NotBoundException nbe){System.err.println(nbe.getStackTrace());}
    }
    }
}
