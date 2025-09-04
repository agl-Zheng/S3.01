package medieval_horizon.test;

import java.io.IOException;
import java.rmi.NotBoundException;

import medieval_horizon.src.Construire;
import medieval_horizon.src.Joueur;
import medieval_horizon.src.Map;

public class testConstruire {
    
    public static void main(String[] args) throws NotBoundException {
        
    Joueur j = new Joueur("A");
    Map map = new Map(10, 10);
    Construire c = new Construire(map);
    System.out.println(map);
    try{map = c.build(j);}
    catch(IOException ioe){ioe.printStackTrace();}
    catch(NotBoundException nbe){nbe.printStackTrace();}
    System.out.println(map);
    }
}