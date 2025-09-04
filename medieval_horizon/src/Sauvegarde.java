package medieval_horizon.src;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.rmi.NotBoundException;

public class Sauvegarde {

    Joueur joueur;
    Map map;

    public static void saveMap(Map map,Joueur joueur) throws NotBoundException {
        String csvFile = "medieval_horizon/data/terrain.csv";
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {

            writer.write(String.join(";"));

            // Écrire les données ligne par ligne
            for(int i = 0; i < 10; i++){
                for(int j = 0; j < 9.; j++){ //TODO Ajout getter taille map
                    writer.write(map.getCellule(i,j).getName());
                    writer.write(";");
                }
                writer.write(map.getCellule(i,9).getName());
                if(i <9){
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveJoueur(Map map,Joueur joueur, int tour) throws NotBoundException, IOException {
        String csvFile = "medieval_horizon/data/joueur.csv";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {

            writer.write(String.join(";" ));
            
            writer.write(joueur.getName());

            for(Ressource ressource: joueur.getRessources()){
                writer.newLine();
                writer.write(ressource.getCount() + "");
                writer.write(";");
                writer.write(ressource.getMax()+ "");
                writer.write(";");
                writer.write(ressource.getIntake()+ "");
                writer.write(";");
                writer.write(ressource.getOuttake()+ "");
            }
            writer.newLine();
            writer.write(tour+"");
        }
    }

    public static void sauvegardePartie(Map map,Joueur joueur, int tour) throws NotBoundException, IOException{
        Path chemin = Paths.get("medieval_horizon/data");
        if(!Files.exists(chemin)){
            Files.createDirectory(chemin);
        }
        saveMap(map, joueur);
        saveJoueur(map, joueur,tour);
        System.out.println("Sauvegarder avec succès !");
    }
}

    

