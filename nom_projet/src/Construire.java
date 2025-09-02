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
            System.out.println(s + "," + bat);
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
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            do {
            ans = br.readLine();
            l = new Location(ans, map);
            stop = ans.equalsIgnoreCase("xx");  
            }while(!l.convert() && !stop);
            br.close();
            System.out.println(l.getX() + "," + l.getY());
            try{this.map.setCellule(this.parseBatiment(battype), l.getX(), l.getY());}
            catch(NotBoundException e){e.printStackTrace();}
            System.out.println(this.map);
        }
        return this.map;
    }
}
