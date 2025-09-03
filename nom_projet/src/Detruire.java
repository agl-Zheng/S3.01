package nom_projet.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.NotBoundException;
import java.util.ArrayList;

public class Detruire {
    private Map map;

    public Detruire(Map map){
        this.map = map;
    }

    public String toString(){
        return "Quelle case voulez-vous détruire : ";
    }

    public Map destruct(Joueur j) throws IOException, NotBoundException{
        System.out.println(this);
        Curseur temp = new Curseur(map);
        System.out.println(map);
        BufferedReader lecteur;
        boolean actif = true;
        ArrayList<Integer> cooConstru = new ArrayList<>();
        Batiment b = new BatimentVide();
        while (actif) {
            Toolbox.clearScreen();
            System.out.println(map);
            lecteur = new BufferedReader(new InputStreamReader(System.in));
            actif = temp.moveCurseur(lecteur);
            cooConstru = temp.getCooCurseur();
            System.out.println(map);
            b = map.getCellule(cooConstru.get(1), cooConstru.get(0));
            if (b instanceof BatimentVide){
                System.out.println("Il n'y a rien à détruire ici");
                actif = true;
            }
        }
        try{this.map.setCellule(new BatimentVide(), cooConstru.get(0), cooConstru.get(1));}
        catch(NotBoundException e){e.printStackTrace();}
        b.disableSpecificRule(j);
        System.out.println(this.map);
        System.out.println("Vous avez détruit un batiment");
        return this.map;
    }
}
