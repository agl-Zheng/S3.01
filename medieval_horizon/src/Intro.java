package medieval_horizon.src;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Intro {
    //Classe qui "libère le main"
        static List<String[]> intro;
        public static String nomUser = "Carle";
        static boolean chargerSauvegarde = false;


        public static void lancerIntro() throws InterruptedException{
            Toolbox.clearScreen();
            try {
                Toolbox.afficherAscii("./medieval_horizon/rsc/logo_titre.txt");
                Thread.sleep(1000);
                Toolbox.clearScreen();
                intro = Toolbox.readCSV("medieval_horizon/rsc/intro.csv");
                if (!intro.isEmpty()) {
                   Toolbox.print(Arrays.toString(intro.get(0)) + Toolbox.ANSI_BLUE);
                } else {
                    Toolbox.print("Erreur, intro vide :(");
                }

                for(int i = 1 ; i < 4 ; i++){
                    System.out.println("");
                    Toolbox.print(Arrays.toString(intro.get(i)));
                    System.out.println("");
                    
                }
               System.out.println(Toolbox.ANSI_RESET);
            } catch (IOException e){
                System.out.println("Erreur intro.java lecture csv" + e.getMessage());
                intro = Collections.emptyList();
            }
            java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
            try {
                System.out.print("Votre choix (1-3) ");
                String input = reader.readLine();
                int choix = Integer.parseInt(input);
                if (choix == 1) {
                Toolbox.print("Quel est votre nom ? : ");
                nomUser = " " + reader.readLine() + " ";
                Toolbox.print( "\n" + Toolbox.ANSI_BLUE + "Bienvenue " + nomUser +" :)" + Toolbox.ANSI_RESET);
                Thread.sleep(1000);
                } else if (choix == 2) { 
                    chargerSauvegarde = true;
                } else if (choix == 3) {
                    //Main.fini=true;
                    System.out.println("Au revoir ! :)");
                            try {
                Thread.sleep(1500); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
                    System.exit(0);
                } else {
                    System.out.println("Choix invalide.");
                }
            } catch (Exception e) {
                System.out.println("exception");
            }
    }

}
