package nom_projet.test;

import java.util.List;

import nom_projet.src.Toolbox;

public class testToolbox {
    public static void main(String[] args) {
        // CSV print
        try {   
            List<String[]> data = Toolbox.readCSV("./nom_projet/test/abc.csv"); // retourne list data
            
            String[] prem = data.get(0);
            for (String value : prem) {
                System.out.print(value + " ");
            }
            System.out.println();

        } catch (java.io.IOException e) {
            System.out.println("=========== ERREUR SCANNER ============");
            e.printStackTrace();
        }
    }

}
