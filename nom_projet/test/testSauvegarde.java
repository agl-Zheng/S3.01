package nom_projet.test;

import nom_projet.src.Map;
import nom_projet.src.Sauvegarde;

import java.io.IOException;
import java.rmi.NotBoundException;

import nom_projet.src.Banque;
import nom_projet.src.Intro;
import nom_projet.src.Joueur;

public class testSauvegarde {
    public static void main(String[] args) throws NotBoundException, IOException{
        Map terrain = new Map(10, 10);
        terrain.setCellule(new Banque(),1,1);
        Joueur j = new Joueur("dd");
        Sauvegarde.sauvegardePartie(terrain, j);
    }
    

}
