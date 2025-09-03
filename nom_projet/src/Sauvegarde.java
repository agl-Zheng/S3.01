package nom_projet.src;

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
    public Sauvegarde(Map map,Joueur joueur) throws IOException{
        this.joueur = joueur;
        this.map = map;
        Path chemin = Paths.get("nom_projet/data");
        if(!Files.exists(chemin)){
            Files.createDirectory(chemin);
        }
    }

    public void saveMap() throws NotBoundException {
        String csvFile = "nom_projet/data/terrain.csv";
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {

            writer.write(String.join(";" ));

            // Écrire les données ligne par ligne
            for(int i = 0; i < 10; i++){
                for(int j = 0; j < 9.; j++){ //TODO Ajout getter taille map
                    writer.write(this.map.getCellule(i,j).getName());
                    writer.write(";");
                }
                writer.write(this.map.getCellule(i,9).getName());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveJoueur() throws NotBoundException, IOException {
        String csvFile = "nom_projet/data/joueur.csv";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {

            writer.write(String.join(";" ));
            
            writer.write(this.joueur.getName());

            for(Ressource ressource: this.joueur.getRessources()){
                writer.newLine();
                writer.write(ressource.getCount() + "");
                writer.write(";");
                writer.write(ressource.getMax()+ "");
                writer.write(";");
                writer.write(ressource.getIntake()+ "");
                writer.write(";");
                writer.write(ressource.getOuttake()+ "");
            }
        }
    }

    public void sauvegardePartie() throws NotBoundException, IOException{
        this.saveMap();
        this.saveJoueur();
        System.out.println("Sauvegarder avec succès !");
    }
}

    

