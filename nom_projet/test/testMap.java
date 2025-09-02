package nom_projet.test;
import java.rmi.NotBoundException;

import nom_projet.src.Maison;
import nom_projet.src.Map;

public class testMap {
    public static void main(String[] args) throws NotBoundException{
        Map temp = new Map(5,5);
        System.out.println(temp);
        temp.setCellule(new Maison(), 2, 2);
        System.out.println(temp);
    }
}
