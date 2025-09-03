package nom_projet.src;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Intro {
    //Classe qui "libère le main"
        List<String[]> intro;
        public String nomUser = "Carle";
        public void lancerIntro(){
            
            Toolbox.clearScreen();
            
            try {
                intro = Toolbox.readCSV("nom_projet/rsc/intro.csv");
                if (!intro.isEmpty()) {
                   Toolbox.print(Arrays.toString(intro.get(0)) + Toolbox.ANSI_BLUE);
                } else {
                    print("Erreur, intro vide :(");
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
                Toolbox.print("Quel est votre nom ? : \n");
                nomUser = " " + reader.readLine() + " ";
                Toolbox.print("Bienvenue " + nomUser +" :)");
                } else if (choix == 2) { 
                    print("Pas encore implémenté");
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

            


            public void print(String text) {
            for (char c : text.toCharArray()) {
                System.out.print(c);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println();
        }

}
