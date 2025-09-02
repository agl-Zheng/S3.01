package nom_projet.src;

public class Intro {
    //Classe qui "libère le main"

   



        public String nom= " ";
        

        public void lancerIntro(){

        try {
            
            Thread.sleep(1500); 
            java.nio.file.Path path = java.nio.file.Paths.get("intro.csv");
            try (java.util.stream.Stream<String> lines = java.nio.file.Files.lines(path)) {
                lines.forEach(System.out::println);
            } catch (java.io.IOException e) {
                System.out.println("Erreur lors de la lecture de intro.csv : " + e.getMessage());
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        

        System.out.println("1. jouer ");
        System.out.println("2. Quitter ");


        try {
            Thread.sleep(1500); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
        try {
            System.out.print("Votre choix: ");
            String input = reader.readLine();
            int choix = Integer.parseInt(input);
            if (choix == 1) {
            System.out.println("Quel est votre nom ? : ");
            nom = reader.readLine();
            } else if (choix == 2) {
                System.out.println("Aurevoir");
                        try {
            Thread.sleep(1500); // pause de 1.5 secondes
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
                System.exit(0);
            } else {
                System.out.println("Choix invalide.");
            }
        } catch (Exception e) {
            System.out.println("choix non valide");
        }
    }

}
