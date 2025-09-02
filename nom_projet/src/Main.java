package nom_projet.src;

import java.rmi.NotBoundException;

public class Main {
    
    public static void main(String[] args) {   

        Argent A = new Argent();
        Eau E = new Eau();
        Materiaux M = new Materiaux();
        Nourriture N = new Nourriture();
        Map map = new Map(10, 10);

        System.out.println(map);
        System.out.println("Argent : "+A.getCount()+"/"+A.getMax()+" (-"+A.getOuttake()+")");
        System.out.println("Eau : "+E.getCount()+"/"+E.getMax()+" (-"+E.getOuttake()+")"); 
        System.out.println("Materiaux : "+M.getCount()+"/"+M.getMax());
        System.out.println("Nourriture : "+N.getCount()+"/"+N.getMax()+" (-"+N.getOuttake()+")"); 
        try{map.setCellule(new Maison(), 3, 2);}
        catch(NotBoundException e){e.printStackTrace();}
        System.out.println(map);
    
    }
}
