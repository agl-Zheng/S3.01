package medieval_horizon.src;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.util.List;

import medieval_horizon.src.Map;

public class ChargePartie {
    private static String filePath = "medieval_horizon/data";

    public static Map chargeMap() throws IOException, NotBoundException{
        Map terrain = new Map(10,10);
        String file = ChargePartie.filePath + "/terrain.csv";
        List<String[]> temp = Toolbox.readCSV(file);
        for(int i = 0; i < temp.size(); i++ ){
            for(int j = 0; j < temp.get(i).length; j++){
                terrain.setCellule(Toolbox.parseBatiment(temp.get(i)[j]), i, j);
            }
        }
        return terrain;
    }

    public static Joueur chargeJoueur() throws IOException, NotBoundException{
        String file = ChargePartie.filePath + "/joueur.csv";
        List<String[]> temp = Toolbox.readCSV(file);
        Joueur joueur = new Joueur(temp.get(0)[0]);
        Ressource[] ressources = joueur.getRessources();
        for(int i = 1; i < temp.size(); i++ ){
            ressources[i-1].setCount(Integer.parseInt(temp.get(i)[0]));
            ressources[i-1].setMax(Integer.parseInt(temp.get(i)[1]));
            ressources[i-1].increaseIntake(Integer.parseInt(temp.get(i)[2]));
            ressources[i-1].increaseOuttake(Integer.parseInt(temp.get(i)[3]));
        }
        return joueur;
    }
}
