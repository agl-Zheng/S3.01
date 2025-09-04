package medieval_horizon.test;

import medieval_horizon.src.Argent;
import medieval_horizon.src.Eau;
import medieval_horizon.src.Nourriture;
import medieval_horizon.src.Population;

public class testRessources {

    public static void main(String[] args) {
        Eau eau = new Eau();
        Population pop = new Population();
        Nourriture nourriture = new Nourriture();
        Argent argent = new Argent();  

        System.out.println(eau);
        System.out.println(pop);
        System.out.println(nourriture);
        System.out.println(argent);
    }
}
