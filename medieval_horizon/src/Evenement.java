package medieval_horizon.src;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class Evenement {
    static ArrayList<Integer> evenement(Joueur joueur) throws IOException{
        String[] tab= Toolbox.readCSVindex("./medieval_horizon/rsc/evenement.csv",(int)(Math.random() * 16));
        if(tab!=null){
            Toolbox.print(tab[6]);
            joueur.getArgentJ().setCount(Integer.parseInt(tab[1]) + joueur.getArgentJ().getCount()); 
            joueur.getPopJ().setCount(Integer.parseInt(tab[2]) + joueur.getPopJ().getCount()); 
            joueur.getEauJ().setCount(Integer.parseInt(tab[3]) + joueur.getEauJ().getCount()); 
            joueur.getNourritureJ().setCount(Integer.parseInt(tab[4]) + joueur.getNourritureJ().getCount()); 
            joueur.getMatJ().setCount(Integer.parseInt(tab[5]) + joueur.getMatJ().getCount());
            ArrayList<Integer> tab2= new ArrayList();
            for (int i = 1; i < 6; i++){
                tab2.add(Integer.parseInt(tab[i]));
            }return tab2;
        }
        return null;
    }
}
