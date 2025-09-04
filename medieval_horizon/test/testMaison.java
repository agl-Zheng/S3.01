package medieval_horizon.test;

import java.io.IOException;
import java.rmi.NotBoundException;

import medieval_horizon.src.Joueur;
import medieval_horizon.src.Map;
import medieval_horizon.src.Menu;

public class testMaison {
    
    public static void main(String[] args) {

        Joueur joueur = new Joueur("nom");
        Map map2 = new Map(10, 10);
        Menu menu;
        
        int i=0;
        int y = 0;
        while (joueur.getArgentJ().getCount()>0 && joueur.getEauJ().getCount()>0 && joueur.getNourritureJ().getCount()>0&&y<11) {
            i++;
            System.out.println("map de " +joueur.getName());
            System.out.println(joueur + "");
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
