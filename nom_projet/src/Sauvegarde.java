package nom_projet.src;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.rmi.NotBoundException;

public class Sauvegarde {

    Joueur joueur;
    Map map;
    public Sauvegarde(Map map){
        // this.joueur = joueur;
        this.map = map;
    }

    public void saveMap(String[] args) throws NotBoundException {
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
            System.out.println("Fichier CSV écrit avec succès !");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveJoueur(String[] args) throws NotBoundException {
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
            System.out.println("Fichier CSV écrit avec succès !");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}

    

