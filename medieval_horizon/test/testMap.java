package medieval_horizon.test;
import java.rmi.NotBoundException;

import medieval_horizon.src.Maison;
import medieval_horizon.src.Map;

public class testMap {
    public static void main(String[] args) throws NotBoundException{
        Map temp = new Map(5,5);
        System.out.println(temp);
        temp.setCellule(new Maison(), 2, 2);
        System.out.println(temp);
    }
}
