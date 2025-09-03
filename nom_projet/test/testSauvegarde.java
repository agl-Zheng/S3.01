package nom_projet.test;

import nom_projet.src.Map;
import nom_projet.src.Sauvegarde;

import java.rmi.NotBoundException;

import nom_projet.src.Banque;

public class testSauvegarde {
    public static void main(String[] args) throws NotBoundException{
        Map terrain = new Map(10, 10);
        terrain.setCellule(new Banque(),1,1);
        Sauvegarde sv = new Sauvegarde(terrain);
        sv.saveMap(args);
    }
    

}
