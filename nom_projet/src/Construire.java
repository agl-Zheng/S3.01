package nom_projet.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.NotBoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Construire {
    private Batiment[] batiments;
    private ArrayList<String> batimentsNames;
    private Map map;
    private Menu menu;

    public Construire(Map map){
        this.map = map;
        this.batiments = new Batiment[]{new Maison()};
        this.batimentsNames = new ArrayList<>();
        for (int i = 0; i < this.batiments.length; i++){
            this.batimentsNames.add(this.batiments[i].getName());
        }
        this.menu = new Menu("Construire", "Que voulez-vous construire", this.batimentsNames, this.map);
    }

    public String toString(){
        return this.menu + "";
    }

    private Batiment parseBatiment(String bat){
        for (String s : this.batimentsNames){
            if (s.equalsIgnoreCase(bat)) {
                return this.batiments[this.batimentsNames.indexOf(bat.toLowerCase())];
            }
        }
        return new BatimentVide();
    }

    public Map build() throws IOException, NotBoundException{
        String ans = "";
        String battype = "";
        Location l = new Location("", map);
        boolean stop = false;
        System.out.println(this);
        if (this.menu.inputValidation()){
            battype = this.menu.getAns();
            System.out.println("Où voulez-vous construire : ");

                Curseur temp = new Curseur(map);
                System.out.println(map);
                BufferedReader lecteur;
                boolean actif = true;
                ArrayList<Integer> cooConstru = new ArrayList<>();
                while (actif) {
                    lecteur = new BufferedReader(new InputStreamReader(System.in));
                    actif = temp.moveCurseur(lecteur);
                    cooConstru = temp.getCooCurseur();
                    System.out.println(map);
                }

            try{this.map.setCellule(this.parseBatiment(battype), cooConstru.get(0), cooConstru.get(1));}
            catch(NotBoundException e){e.printStackTrace();}
            System.out.println(this.map);
            }
        if (!stop){
            System.out.println("vous avez construit un batiment");
        }
        return this.map;
    }
}
