package nom_projet.src;

import java.util.ArrayList;

public class VisuelMap {
    // méthode de génération de la map à intégrer à map :) 

    private Map map = new Map(9, 19);
    public static void main(String[] args) {
        VisuelMap map = new VisuelMap();
        int l = 25; // pas toucher 25 c'est parfait
        int c = 19; //modulable

        ArrayList<Character> symboles = new ArrayList<>(); // mettre l'arraylist de la génération
            if (Math.random() > 0.5) {
                symboles.add('b');
            } else {
                symboles.add(' ');
            }

        map.genererMap(l, c, symboles);
    }

    public void genererMap(int l, int c, ArrayList<Character> symboles) {
        int nbLigne = 0;
        char lettre;

        for (int i = 0; i < l; i++) { // lignes
            if (i % 3 == 0) nbLigne++;

            for (int j = 0; j < c; j++) { // colonnes
                int index = ((nbLigne - 1) * c) + j;

                if (i == 0) {
                    // première ligne affichage coordonnées A B C D
                    lettre = (char) ('A' + j);
                    System.out.print("     " + lettre);
                } else if (i % 3 == 1) { // une fois sur deux genere le haut
                    System.out.print(" ");
                    System.out.print("╔═══╗");
                } else if (i % 3 == 2) {
                    System.out.print(" ║ " + symboles.get(index) + " ║");
                } else if (i % 3 == 0) {
                    if (j == 0) System.out.print(nbLigne);
                    else System.out.print(" ");
                    System.out.print("╚═══╝");
                }
            }
            System.out.print("\n");
        }
    }
}
