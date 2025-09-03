package nom_projet.src;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Toolbox {

   public static final String ANSI_RESET = "\u001b[0m";
   public static final String ANSI_RED = "\u001b[31m";
   public static final String ANSI_GREEN = "\u001b[32m";
   public static final String ANSI_YELLOW = "\u001b[33m";
   public static final String ANSI_BLUE = "\u001b[34m";
   public static final String ANSI_PURPLE = "\u001b[35m";
   public static final String ANSI_CYAN = "\u001b[36m";
   public static final String ANSI_WHITE = "\u001b[37m";

   public static final Batiment[] listeBatiments = new Batiment[]{new Maison(), new Banque(), new Ferme(), new Puit(), new Scierie()};
   public static final ArrayList<String> BatimentsNames = new ArrayList<>(Arrays.asList("maison", "banque", "ferme", "puit", "scierie"));

    //scanner pour read csv et mettre dans list, readCSV(mettre depuis groupe-12 chemin vers csv) utiliser délimiteurs ';' 
    public static List<String[]> readCSV(String filePath) throws java.io.IOException {
        List<String[]> data = new java.util.ArrayList<>();

        try (java.util.Scanner scanner = new java.util.Scanner(new java.io.File(filePath))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(";");
                data.add(values);
            }
        } 
        return data;
    }



    public static void afficherAscii(String pathfile){
        try {
            
            List<String[]> data = readCSV(pathfile);
            
             for (String[] row : data) {
            for (String value : row) {
                try{
                  Thread.sleep(10);  
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                
                System.out.print(ANSI_BLUE + value + " " + ANSI_RESET);
            }

            System.out.println();
        }

        } catch (java.io.IOException e) {
            System.out.println("=======================");
            e.printStackTrace();
        }
}
    



        public static void print(String text) {
            for (char c : text.toCharArray()) {
                System.out.print(c);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println();
        }

        public static void clearScreen() {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }


        public static Batiment parseBatiment(String bat){
            for (String s : BatimentsNames){
                if (s.equalsIgnoreCase(bat)) {
                    return listeBatiments[BatimentsNames.indexOf(bat.toLowerCase())];
                }
            }
            return new BatimentVide();
        }
}
