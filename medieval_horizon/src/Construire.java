package medieval_horizon.src;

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
    private boolean quit;

    public Construire(Map map){
        this.map = map;
        this.batiments = new Batiment[]{new Maison(), new Banque(), new Puit(), new Ferme(), new Scierie(), new Depot()};
        this.batimentsNames = new ArrayList<>();
        for (int i = 0; i < this.batiments.length; i++){
            this.batimentsNames.add(this.batiments[i].getName());
        }
        this.menu = new Menu("Construire", "Que voulez-vous construire", this.batimentsNames, this.map);
        quit = true;
    }

    public String toString(Joueur j){
        return Toolbox.encadrer1(j.toString()) + "\n" + Toolbox.encadrer2(this.menu.toString()) + "";
    }

    private Batiment parseBatiment(String bat){
        for (String s : this.batimentsNames){
            if (s.equalsIgnoreCase(bat) || s.substring(0,1).equals(bat)) {
                return this.batiments[this.batimentsNames.indexOf(s.toLowerCase())];
            }
        }
        return new BatimentVide();
    }

    public Map build(Joueur j) throws IOException, NotBoundException, InterruptedException{
        String battype = "";
        this.toString(j);
        Toolbox.clearScreen();
        System.out.println(this.toString(j));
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
                quit = true;
                Toolbox.clearScreen();
                System.out.println(map);
                System.out.println("Déplaces-toi avec Z, Q, S ou D. Appuies sur V pour Valider, et X pour revenir en arrière.");
                System.out.println("N'oublies pas d'appuyer sur Entrée [↵] après chaque touche !\n");
                lecteur = new BufferedReader(new InputStreamReader(System.in));
                boolean[] tab = temp.moveCurseur(lecteur, true, quit);
                actif = tab[0];
                quit = tab[1];
                cooConstru = temp.getCooCurseur();
                System.out.println(map);
                tempb = map.getCellule(cooConstru.get(1) , cooConstru.get(0));
            }
            if (!quit){
                Batiment b = this.parseBatiment(battype);
                try{this.map.setCellule(b, cooConstru.get(0), cooConstru.get(1));}
                catch(NotBoundException e){e.printStackTrace();}
    
                j.decreaseRes(new int[]{b.getMoney(), 0, b.getMaterial(), 0, 0});
                b.applySpecificRule(j);
            }

            System.out.println(this.map);
        }
        return this.map;
    }
}