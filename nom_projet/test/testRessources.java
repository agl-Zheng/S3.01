package nom_projet.test;

import nom_projet.src.Argent;
import nom_projet.src.Eau;
import nom_projet.src.Nourriture;
import nom_projet.src.Population;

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
