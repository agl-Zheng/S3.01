package nom_projet.src;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.util.List;
import nom_projet.src.Map;

public class ChargePartie {
    private static String filePath = "nom_projet/data";

    public static Map chargeMap() throws IOException, NotBoundException{
        Map terrain = new Map(10,10);
        String file = ChargePartie.filePath + "/terrain.csv";
        List<String[]> temp = Toolbox.readCSV(file);
        for(int i = 0; i < temp.size(); i++ ){
            for(int j = 0; j < temp.get(i).length; j++){
                System.out.println(i);
                terrain.setCellule(Toolbox.parseBatiment(temp.get(i)[j]), i, j);
            }
        }
        return terrain;
    }

    public static Joueur chargeJoueur() throws IOException, NotBoundException{
        Joueur terrain = new Joueur(filePath);
        String file = ChargePartie.filePath + "/joueur.csv";
        List<String[]> temp = Toolbox.readCSV(file);
        for(int i = 1; i < temp.size(); i++ ){
            for(int j = 0; j < temp.get(i).length; j++){
                System.out.println(i);
                terrain.setCellule(Toolbox.parseBatiment(temp.get(i)[j]), i, j);
            }
        }
        
    }
}
