package nom_projet.src;

public class Evenement {
    static String evenement(Joueur joueur){
        String[] tab= Toolbox.readCSVindex("./nom_projet/rsc/evenement.csv",(int)(Math.random() * 16));
        if(tab[6]==null){
            Toolbox.print(tab[6]);
            joueur.getArgentJ().setCount(Integer.parseInt(tab[1]) + joueur.getArgentJ().getCount()); 
            joueur.getPopJ().setCount(Integer.parseInt(tab[2]) + joueur.getArgentJ().getCount()); 
            joueur.getEauJ().setCount(Integer.parseInt(tab[3]) + joueur.getArgentJ().getCount()); 
            joueur.getNourritureJ().setCount(Integer.parseInt(tab[4]) + joueur.getArgentJ().getCount()); 
            joueur.getMatJ().setCount(Integer.parseInt(tab[5]) + joueur.getArgentJ().getCount());
        }
    }
}
