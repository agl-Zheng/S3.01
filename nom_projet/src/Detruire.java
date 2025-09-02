package nom_projet.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.NotBoundException;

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
        Location l = new Location("", map);
        boolean stop = false;
        System.out.println(this);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        do{
            ans = br.readLine();
            l = new Location(ans, map);
            stop = ans.equalsIgnoreCase("xx");  
        }while(!l.convert() && !stop);
        try{this.map.setCellule(new BatimentVide(), l.getX(), l.getY());}
        catch(NotBoundException e){e.printStackTrace();}
        System.out.println(this.map);
        System.out.println("Vous avez détruit un batiment");
        return this.map;
    }
}
