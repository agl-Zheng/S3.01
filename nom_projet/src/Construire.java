package nom_projet.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.NotBoundException;
import java.util.ArrayList;

public class Construire {
    private Batiment[] batiments;
    private ArrayList<String> batimentsNames;
    private Map map;
    private Menu menu;

    public Construire(Map map){
        this.map = map;
        this.batiments = new Batiment[]{new Maison(), new Banque(), new Puit(), new Ferme(), new Scierie(), new Depot()};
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

    public Map build(Joueur j) throws IOException, NotBoundException{
        String battype = "";
        System.out.println(this);
        if (this.menu.inputValidation()){
            battype = this.menu.getAns();
            System.out.println("Où voulez-vous construire : ");

            Curseur temp = new Curseur(map);
            System.out.println(map);
            BufferedReader lecteur;
            boolean actif = true;
            ArrayList<Integer> cooConstru = new ArrayList<>();
            Batiment tempb = new BatimentVide();
            while (actif) {
                Toolbox.clearScreen();
                System.out.println(map);
                lecteur = new BufferedReader(new InputStreamReader(System.in));
                actif = temp.moveCurseur(lecteur);
                cooConstru = temp.getCooCurseur();
                System.out.println(map);
                tempb = map.getCellule(cooConstru.get(1) , cooConstru.get(0));
                if (!(tempb instanceof BatimentVide)){
                    System.out.println("Il y a déjà un batiment ici");
                    actif = true;
                }
            }
            Batiment b = this.parseBatiment(battype);
            try{this.map.setCellule(b, cooConstru.get(0), cooConstru.get(1));}
            catch(NotBoundException e){e.printStackTrace();}

            j.decreaseRes(new int[]{b.getMoney(), 0, b.getMaterial(), 0, 0});
            b.applySpecificRule(j);

            System.out.println(this.map);
        }
        return this.map;
    }
}