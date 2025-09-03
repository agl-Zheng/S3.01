package nom_projet.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.NotBoundException;
import java.util.ArrayList;

public class Detruire {
    private Map map;
    private Construire construire;

    public Detruire(Map map){
        this.map = map;
        this.construire = new Construire(this.map);
    }

    public String toString(){
        return "Quelle case voulez-vous détruire : ";
    }

    public Map destruct() throws IOException, NotBoundException{
        String ans = "";
        boolean stop = false;
        System.out.println(this);
        Curseur temp = new Curseur(map);
        System.out.println(map);
        BufferedReader lecteur;
        boolean actif = true;
        ArrayList<Integer> cooConstru = new ArrayList<>();
        while (actif) {
            Toolbox.clearScreen();
            System.out.println(map);
            lecteur = new BufferedReader(new InputStreamReader(System.in));
            actif = temp.moveCurseur(lecteur);
            cooConstru = temp.getCooCurseur();
            System.out.println(map);
        }
        try{this.map.setCellule(new BatimentVide(), cooConstru.get(0), cooConstru.get(1));}
        catch(NotBoundException e){e.printStackTrace();}
        System.out.println(this.map);
        System.out.println("Vous avez détruit un batiment");
        return this.map;
    }
}
