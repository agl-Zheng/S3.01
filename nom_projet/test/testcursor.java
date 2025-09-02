package nom_projet.test;

import java.rmi.NotBoundException;
import java.util.ArrayList;


import nom_projet.src.Curseur;
import nom_projet.src.Map;

public class testcursor {
    public static void main(String[] args) throws NotBoundException{
        Map terrain = new Map(10, 10);;
        Curseur temp = new Curseur(terrain);
        // temp.moveCurseur();
        System.out.println(terrain);
    }
}
