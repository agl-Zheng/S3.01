package medieval_horizon.test;

import java.io.IOException;
import java.rmi.NotBoundException;

import medieval_horizon.src.Detruire;
import medieval_horizon.src.Joueur;
import medieval_horizon.src.Maison;
import medieval_horizon.src.Map;

public class testDetruire {
    public static void main(String[] args) throws NotBoundException {
    
    Joueur joueur = new Joueur("");

    int x = 10;
    Map map = new Map(10, 10);
    for (int i = 0; i < x; i++){
        for (int j = 0; j < x; j++){
            map.setCellule(new Maison(), i, j);
        }
    }
    Detruire d = new Detruire(map);
    System.out.println(map);
    try{map = d.destruct(joueur);}
    catch(IOException ioe){ioe.printStackTrace();}
    catch(NotBoundException nbe){nbe.printStackTrace();}
    }
}
