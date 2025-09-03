package nom_projet.src;

import java.io.IOException;
import java.rmi.NotBoundException;

import nom_projet.test.testToolbox;

public class Main {

    public static void main(String[] args) throws NotBoundException, InterruptedException, IOException {  
        Toolbox.clearScreen(); 
        Intro.lancerIntro();
        Joueur joueur ;
        Map map2;
        if(Intro.chargerSauvegarde){
            map2 = ChargePartie.chargeMap();
            joueur = ChargePartie.chargeJoueur();
        }else {
            joueur = new Joueur(Intro.nomUser);
            map2 = new Map(10, 10);
        }
        Menu menu;
        
        int i=0;
        int y=0;
        while (joueur.getArgentJ().getCount()>0 && joueur.getEauJ().getCount()>0 && joueur.getNourritureJ().getCount()>0&&y<11) {
            Toolbox.clearScreen();
            i++;
            menu = new Menu("Menu principal", "Que voulez vous faire",new String[]{"Construire","Detruire","Passer","Sauvegarder","Quitter"}, map2);
            boolean tour=true;
            while(tour){
                Toolbox.clearScreen();
                System.out.println(map2);
                System.out.println("map de " +joueur.getName() + "\n---");
                System.out.println(joueur);
                System.out.println("tour "+i);
                System.out.println(menu);
                try{tour=menu.calls(joueur);}
                catch(IOException e){System.err.println(e.getStackTrace());}
                catch(NotBoundException nbe){System.err.println(nbe.getStackTrace());}
            }
            if(i>3){
                
                } 
            }
            joueur.getArgentJ().updateCompteur();
            joueur.getEauJ().updateCompteur();
            joueur.getMatJ().updateCompteur();
            joueur.getNourritureJ().updateCompteur();
            joueur.getPopJ().updateCompteur();
            y++;
        }
        String res = "";
        for (Ressource r : joueur.getRessources()){
            if (r.count < 0) res = r.getClass() + "";
        }
        Toolbox.print("-----------------------------------------------------------------------");
        Toolbox.print("Vous n'avez plus assez de : " + res);
        Toolbox.print("Fin de partie :) Merci d'avoir joué !!");
    }
}
