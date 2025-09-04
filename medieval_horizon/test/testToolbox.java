package medieval_horizon.test;

import java.util.List;

import medieval_horizon.src.Toolbox;

public class testToolbox {
    public static void main(String[] args) throws InterruptedException {
        // CSV print
        try {   
            List<String[]> data = Toolbox.readCSV("./medieval_horizon/test/abc.csv"); // retourne list data
            Toolbox.afficherAscii("./medieval_horizon/rsc/logo.txt");
            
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
