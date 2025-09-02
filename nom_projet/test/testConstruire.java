package nom_projet.test;

import java.io.IOException;
import java.rmi.NotBoundException;

import nom_projet.src.Construire;
import nom_projet.src.Maison;
import nom_projet.src.Map;

public class testConstruire {
    
    public static void main(String[] args) throws NotBoundException {
        
    Map map = new Map(10, 10);
    Construire c = new Construire(map);
    map.setCellule(new Maison(), 1, 3);
    System.out.println(map);
    try{map = c.build();}
    catch(IOException ioe){ioe.printStackTrace();}
    catch(NotBoundException nbe){nbe.printStackTrace();}
    System.out.println(map);
    }
}