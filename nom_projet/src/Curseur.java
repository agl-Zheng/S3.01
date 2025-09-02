package nom_projet.src;

import java.rmi.NotBoundException;
import java.util.Scanner;
import java.util.ArrayList;


public class Curseur {
    Map map;
    ArrayList<Integer> coo;

    public Curseur(Map map) throws NotBoundException{
        this.map = map;
        this.coo = new ArrayList<Integer>();
        this.coo.add(0);
        this.coo.add(0);

        Maison croix = new Maison();
        croix.setSymbol('X');
        this.map.setCellule(croix, 1, 1);
    }

    public void moveCurseur(){
        Scanner lecteur = new Scanner(System.in);
        String direction = lecteur.nextLine();
        System.out.println(direction);
        lecteur.close();
        if(direction.length()==1){
            
        }else{
            System.out.println("Entréen invalide");
        }

    }
}
