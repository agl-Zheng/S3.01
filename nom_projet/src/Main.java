package nom_projet.src;

import java.io.IOException;
import java.rmi.NotBoundException;
import nom_projet.*;

public class Main {

    public static void main(String[] args) throws NotBoundException {   

        // Argent A = new Argent();
        // Eau E = new Eau();
        // Materiaux M = new Materiaux();
        // Nourriture N = new Nourriture();
        // Map map = new Map(10, 10);

        // System.out.println(map);
        // System.out.println("Argent : "+A.getCount()+"/"+A.getMax()+" (-"+A.getOuttake()+")");
        // System.out.println("Eau : "+E.getCount()+"/"+E.getMax()+" (-"+E.getOuttake()+")"); 
        // System.out.println("Materiaux : "+M.getCount()+"/"+M.getMax());
        // System.out.println("Nourriture : "+N.getCount()+"/"+N.getMax()+" (-"+N.getOuttake()+")"); 
        // try{map.setCellule(new Maison(), 3, 2);}
        // catch(NotBoundException e){e.printStackTrace();}
        // System.out.println(map);
        String nom=" ";
        System.out.println("Bienvenu dans Medieval Horizon !");
        try {
            Thread.sleep(1500); // pause de 1.5 secondes
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Que voulez vous faire ?");
        System.out.println("1. jouer ");
        System.out.println("2. Quitter ");
        try {
            Thread.sleep(1500); // pause de 1.5 secondes
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
        try {
            System.out.print("Votre choix: ");
            String input = reader.readLine();
            int choix = Integer.parseInt(input);
            if (choix == 1) {
            System.out.println("Quel est votre nom ? : ");
            nom = reader.readLine();
            } else if (choix == 2) {
                System.out.println("Aurevoir");
                        try {
            Thread.sleep(1500); // pause de 1.5 secondes
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
                System.exit(0);
            } else {
                System.out.println("Choix invalide.");
            }
        } catch (Exception e) {
            System.out.println("choix non valide");
        }

        Joueur joueur = new Joueur(nom);
        Map map2 = new Map(10, 10);
        Menu menu;
        while (joueur.getArgentJ().getCount()>0 && joueur.getEauJ().getCount()>0 && joueur.getNourritureJ().getCount()>0) {
            System.out.println(map2);
            System.out.println("map de " +joueur.getName());
            menu = new Menu("Menu principale", "Que voulez vous faire",new String[]{"Construire","Detruire","Passer"}, map2);
           for (int i = 0; i < 3; i++){
                System.out.println(map2);
                System.out.println(menu);
                try{menu.calls();}
        
                catch(IOException e){System.err.println(e.getStackTrace());}
                catch(NotBoundException nbe){System.err.println(nbe.getStackTrace());}
                i++;
            }
            joueur.getArgentJ().setOuttake(50);
            joueur.getArgentJ().updateCompteur();
        }
    }
}
