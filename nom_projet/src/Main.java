package nom_projet.src;

import java.io.IOException;
import java.rmi.NotBoundException;

public class Main {

    public static void main(String[] args) throws NotBoundException {   
        // String nom=" ";
        // System.out.println("Bienvenue dans Medieval Horizon !");
        // try {
        //     Thread.sleep(1500); // pause de 1.5 secondes
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }
        // System.out.println("Que voulez vous faire ?");
        // System.out.println("1. jouer ");
        // System.out.println("2. Quitter ");
        // try {
        //     Thread.sleep(1500); // pause de 1.5 secondes
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }
        // java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
        // try {
        //     System.out.print("Votre choix: ");
        //     String input = reader.readLine();
        //     int choix = Integer.parseInt(input);
        //     if (choix == 1) {
        //     System.out.println("Quel est votre nom ? : ");
        //     nom = reader.readLine();
        //     } else if (choix == 2) {
        //         System.out.println("Aurevoir");
        //                 try {
        //     Thread.sleep(1500); // pause de 1.5 secondes
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }
        //         System.exit(0);
        //     } else {
        //         System.out.println("Choix invalide.");
        //     }
        // } catch (Exception e) {
        //     System.out.println("choix non valide");
        // }
        Intro.lancerIntro();
        Joueur joueur = new Joueur(Intro.nomUser);
        Map map2 = new Map(10, 10);
        Menu menu;
        
        int i=0;
        int y=0;
        while (joueur.getArgentJ().getCount()>0 && joueur.getEauJ().getCount()>0 && joueur.getNourritureJ().getCount()>0&&y<11) {
            i++;
            System.out.println("map de " +joueur.getName() + "\n---");
            System.out.println(joueur);
            menu = new Menu("Menu principale", "Que voulez vous faire",new String[]{"Construire","Detruire","Passer"}, map2);
            boolean tour=true;
            while(tour){
                System.out.println(map2);
                System.out.println("tour "+i);
                System.out.println(menu);
                try{tour=menu.calls(joueur);}
                catch(IOException e){System.err.println(e.getStackTrace());}
                catch(NotBoundException nbe){System.err.println(nbe.getStackTrace());}
            }
            y++;
        }
    }
}
