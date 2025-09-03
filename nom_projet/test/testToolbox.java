package nom_projet.test;

import java.util.List;



import nom_projet.src.Toolbox;

public class testToolbox {
    public static void main(String[] args) throws InterruptedException {
        // CSV print
        try {   
            List<String[]> data = Toolbox.readCSV("./nom_projet/test/abc.csv"); // retourne list data
            Toolbox.afficherAscii("./nom_projet/rsc/logo.txt");
            
        for (String[] row : data) {
            for (String value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        } catch (java.io.IOException e) {
            System.out.println("=======================");
            e.printStackTrace();
        }
    }




}
