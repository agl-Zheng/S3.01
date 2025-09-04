package medieval_horizon.test;

import java.io.IOException;
import java.rmi.NotBoundException;

import medieval_horizon.src.Banque;
import medieval_horizon.src.Intro;
import medieval_horizon.src.Joueur;
import medieval_horizon.src.Map;
import medieval_horizon.src.Sauvegarde;

public class testSauvegarde {
    public static void main(String[] args) throws NotBoundException, IOException{
        Map terrain = new Map(10, 10);
        terrain.setCellule(new Banque(),1,1);
        Joueur j = new Joueur("dd");
        Sauvegarde.sauvegardePartie(terrain, j);
    }
    

}
