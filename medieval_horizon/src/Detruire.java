package medieval_horizon.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.NotBoundException;
import java.util.ArrayList;

public class Detruire {
    private Map map;
    private boolean quit;

    public Detruire(Map map){
        this.map = map;
    }

    public String toString(){
        return "Quelle case voulez-vous détruire : ";
    }

    public Map destruct(Joueur j) throws IOException, NotBoundException, InterruptedException{
        System.out.println(this);
        Curseur temp = new Curseur(map);
        System.out.println(map);
        BufferedReader lecteur;
        boolean actif = true;
        ArrayList<Integer> cooConstru = new ArrayList<>();
        Batiment b = new BatimentVide();
        while (actif) {
            quit = true;
            Toolbox.clearScreen();
            System.out.println(map);
            System.out.println("Déplaces-toi avec Z, Q, S ou D. Appuies sur V pour Valider, et X pour revenir en arrière.");
            System.out.println("N'oublies pas d'appuyer sur Entrée [↵] après chaque touche !\n");
            lecteur = new BufferedReader(new InputStreamReader(System.in));
            boolean[] tab = temp.moveCurseur(lecteur, false, quit);
            actif = tab[0];
            quit = tab[1];
            cooConstru = temp.getCooCurseur();
            System.out.println(map);
            b = map.getCellule(cooConstru.get(1), cooConstru.get(0));
        }
        if(!quit){
            try{this.map.setCellule(new BatimentVide(), cooConstru.get(0), cooConstru.get(1));}
            catch(NotBoundException e){e.printStackTrace();}
            b.disableSpecificRule(j);
            Toolbox.print("Vous avez détruit un batiment");
            Thread.sleep(500);
        }
        System.out.println(this.map);
        return this.map;
    }
}
