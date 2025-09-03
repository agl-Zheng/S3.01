package nom_projet.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.rmi.NotBoundException;
import java.util.Scanner;
import java.util.ArrayList;


public class Curseur {
    Map map;
    ArrayList<Integer> coo;
    Batiment buffer;

    public Curseur(Map map) throws NotBoundException{
        this.map = map;
        this.coo = new ArrayList<Integer>();
        this.coo.add(0);
        this.coo.add(0);

        BatimentVide croix = new BatimentVide();
        croix.setSymbol('X');
        this.buffer = this.map.getCellule(0, 0);
        this.map.setCellule(croix, 0, 0);
    }

    public boolean moveCurseur(BufferedReader lecteur) throws NotBoundException, IOException{
        this.map.setCellule(buffer,this.coo.get(0) , this.coo.get(1));
        String entree = lecteur.readLine();
        System.out.println(entree);
        if(entree.length()==1){
            char direction = entree.charAt(0);
            if(direction == 'd' && this.coo.get(0) < 10){ //TODO Faire get nb colonne 
                this.coo.set(0, this.coo.get(0)+ 1);
            }
            else if(direction == 'q' && this.coo.get(0) > 0){
                this.coo.set(0, this.coo.get(0)- 1);
            }
            else if(direction == 's' && this.coo.get(1) < 10){
                this.coo.set(1, this.coo.get(1)+ 1);
            }
            else if(direction == 'z' && this.coo.get(1) > 0){
                this.coo.set(1, this.coo.get(1)- 1);
            }else if(direction == 'v'){
                this.map.setCellule(buffer,this.coo.get(0) , this.coo.get(1));
                return false;
            }
            else{
                System.out.println("Entréen invalide");
            }
            this.buffer = this.map.getCellule(this.coo.get(1), this.coo.get(0));
        }else{
            System.out.println("Entréen invalide");
        }
        BatimentVide croix = new BatimentVide();
        croix.setSymbol('X');
        this.map.setCellule(croix, this.coo.get(0), this.coo.get(1));
        return true;
    }

    public ArrayList<Integer> getCooCurseur() throws NotBoundException{
        return this.coo;
    }
}
