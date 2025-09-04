package medieval_horizon.src;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Toolbox {

   public static final String ANSI_RESET = "\u001b[0m";
   public static final String ANSI_RED = "\u001b[31m";
   public static final String ANSI_GREEN = "\u001b[32m";
   public static final String ANSI_YELLOW = "\u001b[33m";
   public static final String ANSI_BLUE = "\u001b[34m";
   public static final String ANSI_PURPLE = "\u001b[35m";
   public static final String ANSI_CYAN = "\u001b[36m";
   public static final String ANSI_WHITE = "\u001b[37m";
   public static final String ANSI_GREY = "\u001b[90m";

   public static final Batiment[] listeBatiments = new Batiment[]{new Maison(), new Banque(), new Ferme(), new Puit(), new Scierie(), new Depot()};
   public static final ArrayList<String> BatimentsNames = new ArrayList<>(Arrays.asList("maison", "banque", "ferme", "puit", "scierie", "depot"));

    //scanner pour read csv et mettre dans list, readCSV(mettre depuis groupe-12 chemin vers csv) utiliser délimiteurs ';' 
    public static List<String[]> readCSV(String filePath) throws java.io.IOException {
        List<String[]> data = new ArrayList<>();

        try (Scanner scanner = new Scanner(new java.io.File(filePath))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(";");
                data.add(values);
            }
        } 
        return data;
    }

    public static String[] readCSVindex(String filePath, int index) throws IOException {
        int currentLine = 1;
        String[] tab = null;

        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (currentLine == index) { // a trouvé la ligne
                    tab = line.split(";");
                    break;
                }
                currentLine++;
            }
        }
        return tab;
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
    
    public static void messageEntreeInv(){
        Toolbox.clearScreen();
        System.out.println("Entrée invalide");
        try{
            Thread.sleep(1000);  
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static String encadrer1(String texte){
        String barre = "";
        
        for (int i = 0 ; i<texte.length() ; i++){
            barre += "-";
        }
        
        return "┍" + barre + "┑ \n " + texte + " \n" + "┕" + barre + "┙" ;
    }


    public static String encadrer2(String texte){
        String barre = "";
        
        for (int i = 0 ; i<texte.length() ; i++){
            barre += "█";
        }
        
        return ANSI_BLUE + "▒" + barre + "▒ \n " + texte + " \n" + "▒" + barre + "▒" + ANSI_RESET;
    }
    
    public static void aucuneSauvegardeMsg() throws InterruptedException{
        Toolbox.print("Acune Sauvegarde, lancement d'une nouvelle partie");
        Thread.sleep(1000);
    }
}
