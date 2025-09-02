package nom_projet.test;

import java.io.IOException;
import java.rmi.NotBoundException;

import nom_projet.src.Detruire;
import nom_projet.src.Maison;
import nom_projet.src.Map;

public class testDetruire {
    public static void main(String[] args) throws NotBoundException {
    
    int x = 10;
    Map map = new Map(10, 10);
    for (int i = 0; i < x; i++){
        for (int j = 0; j < x; j++){
            map.setCellule(new Maison(), i, j);
        }
    }
    Detruire d = new Detruire(map);
    System.out.println(map);
    try{map = d.destruct();}
    catch(IOException ioe){ioe.printStackTrace();}
    catch(NotBoundException nbe){nbe.printStackTrace();}
    System.out.println(map);
    }
}
