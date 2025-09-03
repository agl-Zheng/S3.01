package nom_projet.src;

import java.io.IOException;
import java.rmi.NotBoundException;

public class Main {

    public static void main(String[] args) throws NotBoundException {   
        Intro.lancerIntro();
        Joueur joueur = new Joueur(Intro.nomUser);
        Map map2 = new Map(10, 10);
        Menu menu;
        
        int i=0;
        int y=0;
        while (joueur.getArgentJ().getCount()>0 && joueur.getEauJ().getCount()>0 && joueur.getNourritureJ().getCount()>0&&y<11) {
            i++;
            System.out.println("map de " +joueur.getName() + "\n---");
            menu = new Menu("Menu principale", "Que voulez vous faire",new String[]{"Construire","Detruire","Passer"}, map2);
            boolean tour=true;
            while(tour){
                System.out.println(joueur);
                System.out.println(map2);
                System.out.println("tour "+i);
                System.out.println(menu);
                try{tour=menu.calls(joueur);}
                catch(IOException e){System.err.println(e.getStackTrace());}
                catch(NotBoundException nbe){System.err.println(nbe.getStackTrace());}
            }
            joueur.getArgentJ().updateCompteur();
            joueur.getEauJ().updateCompteur();
            joueur.getMatJ().updateCompteur();
            joueur.getNourritureJ().updateCompteur();
            joueur.getPopJ().updateCompteur();
            y++;
        }
        Toolbox.print("Fin de partie :) Merci d'avoir joué !!");
    }
}
